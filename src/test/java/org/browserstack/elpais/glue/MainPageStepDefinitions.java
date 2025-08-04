package org.browserstack.elpais.glue;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.io.FileUtils;
import org.browserstack.elpais.pages.ArticleDetailsPage;
import org.browserstack.elpais.pages.BasePage;
import org.browserstack.elpais.pages.MainPage;
import org.browserstack.elpais.pages.OpinionPage;
import org.browserstack.elpais.utils.DriverManager;
import org.browserstack.elpais.utils.TranslatorUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;

public class MainPageStepDefinitions extends BasePage {

  Map<String, List<String>> articles = new HashMap<>();
  MainPage mainPage;
  OpinionPage opinionPage;
  ArticleDetailsPage articleDetailsPage;

  @Given("user navigated to the website")
  public void user_is_navigated_to_the_website() {
    String browser = ((RemoteWebDriver) DriverManager.getDriver()).getCapabilities()
        .getBrowserName();
    System.out.println("Running test on browser: " + browser);
    mainPage = new MainPage(DriverManager.getDriver());
    DriverManager.getDriver().navigate().to("https://www.elpais.com/");

    List<WebElement> acceptButtons = mainPage.getAcceptButton();
    if (!acceptButtons.isEmpty()) {
      clickElement(mainPage.getAcceptButton().get(0));
    }
  }

  @When("user is on main page of the website")
  public void user_is_on_main_page_of_the_website() {
    Assert.assertTrue(mainPage.getElpaisLogo().isDisplayed());
  }

  @Then("page text is displayed in language Spanish")
  public void page_text_is_displayed_in_language_spanish() {
    String lang = mainPage.getHtml().getAttribute("lang");
    Assert.assertEquals(lang, "es-ES");
  }

  @When("user navigates to opinion section")
  public void userIsNavigateToOpinionSection() {
    clickElement(mainPage.getOpinion());
  }

  @Then("user fetch the first articles in the section and store in {string}")
  public void userFetchTheFirstArticlesInTheSection(String label) {
    opinionPage = new OpinionPage(DriverManager.getDriver());
    List<WebElement> articleTitles = opinionPage.getArticleTitle();
    List<String> firstFiveArticles = new ArrayList<>();
    for (int i = 0; i < 5 && i < opinionPage.getArticleTitle().size(); i++) {
      firstFiveArticles.add(articleTitles.get(i).getAttribute("href"));
    }
    articles.put(label, firstFiveArticles);
  }

  @And("user print each article’s title and content in Spanish from {string}")
  public void userPrintEachArticleSTitleAndContentInSpanish(String firstFiveArticles) {
    articleDetailsPage = new ArticleDetailsPage(DriverManager.getDriver());
    List<String> articleUrls = articles.get(firstFiveArticles);
    for (String articleUrl : articleUrls) {
      goToArticleDetailsPage(articleUrl);
      String articleTitle = articleDetailsPage.getArticleTitle().getText();
      System.out.println("Title: " + articleTitle);
      List<WebElement> articleContent = List.of();
      try {
        articleContent = waitForElementsVisible(
            By.cssSelector("article .clearfix p[class]"));
        System.out.println("Content: ");
      } catch (TimeoutException e) {
        if (!articleDetailsPage.getSubscriptionLinkFreemium().isEmpty()) {
          System.out.println("This content need subscription");
        } else {
          System.out.println("This is no content to print");
        }
      }

      for (int i = 0; i < articleContent.size(); i++) {
        try {
          WebElement paragraph = DriverManager.getDriver()
              .findElements(By.cssSelector("article .clearfix p[class]")).get(i);
          scrollToElement(paragraph);
          System.out.println(paragraph.getText());
        } catch (StaleElementReferenceException e) {
          System.out.println("Skipped a stale paragraph element");
        }
      }
      if (articleContent.isEmpty()) {
        try {
          System.out.println("Summary: ");
          System.out.println(articleDetailsPage.getArticleSummary().getText().trim());
        } catch (Exception e) {
          System.out.println("No summary or paragraphs found.");
        }
      }
      System.out.println(
          "===========================================================================================================================================================");
    }
  }

  @And("user download the cover image of each article if available")
  public void userDownloadTheCoverImageOfEachArticleIfAvailable() throws Exception {
    List<String> articleUrls = articles.get("firstFiveArticles");
    File folder = new File("target/images");
    if (!folder.exists()) {
      folder.mkdirs();
    }
    for (String articleUrl : articleUrls) {
      goToArticleDetailsPage(articleUrl);
      if (articleDetailsPage.hasImage()) {
        URL imgUrl = new URL(articleDetailsPage.getArticleImage().getAttribute("src"));
        File outputFile = new File(
            "target/images/" + articleDetailsPage.getArticleTitle().getText()
                .replaceAll("[^a-zA-Z0-9]", "_") + ".jpg");
        FileUtils.copyURLToFile(imgUrl, outputFile);
        System.out.println("Downloaded image " + outputFile.getName());
      }
    }
  }

  @And("user translate each title to English using Translation API and print")
  public void userTranslateEachTitleToEnglishUsingTranslationAPI()
      throws JsonProcessingException {
    List<String> articleUrls = articles.get("firstFiveArticles");
    for (String articleUrl : articleUrls) {
      goToArticleDetailsPage(articleUrl);
      String translatedText = TranslatorUtil.translateToEnglish(
          articleDetailsPage.getArticleTitle().getText());
      System.out.println("Translated Title: " + translatedText);
    }
  }

  @And("user analyze the translated titles for repeated words")
  public void userAnalyzeTheTranslatedTitlesForRepeatedWords() throws JsonProcessingException {
    List<String> articleUrls = articles.get("firstFiveArticles");
    List<String> words = new ArrayList<>();
    boolean wordAppearTwice = false;
    for (String articleUrl : articleUrls) {
      goToArticleDetailsPage(articleUrl);
      String translatedText = TranslatorUtil.translateToEnglish(
          articleDetailsPage.getArticleTitle().getText());
      words.addAll(List.of(translatedText.split(" ")));
    }
    Map<String, Integer> wordCount = new HashMap<>();
    for (String word : words) {
      wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
    }

    for (Entry<String, Integer> entry : wordCount.entrySet()) {
      if (entry.getValue() > 2) {
        System.out.println("Word that appear more than twice: " + entry.getKey());
        wordAppearTwice = true;
      }
    }
    if (!wordAppearTwice) {
      System.out.println("No word that appear more than twice exists");
    }
  }

  public void goToArticleDetailsPage(String articleUrl) {
    DriverManager.getDriver().get(articleUrl);
    waitForPageToLoad();
  }
}
