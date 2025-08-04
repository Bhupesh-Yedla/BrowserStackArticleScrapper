package org.browserstack.elpais.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ArticleDetailsPage {

  private final WebDriver driver;

  public ArticleDetailsPage(WebDriver driver) {
    this.driver = driver;
    PageFactory.initElements(driver, this);
  }

  @FindBy(css = "h1.a_t")
  private WebElement articleTitle;

  @FindBy(css = "h2.a_st")
  private WebElement articleSummary;

  By articleContent = By.cssSelector(".clearfix p");

  @FindBy(css = "figure img[loading=eager]")
  private WebElement articleImage;

  @FindBy(css = "#suscriptionLinkFreemium")
  private List<WebElement> subscriptionLinkFreemium;

  public WebElement getArticleTitle() {
    return articleTitle;
  }

  public List<WebElement> getArticleContent() {
    return driver.findElements(articleContent);
  }

  public WebElement getArticleSummary() {
    return articleSummary;
  }

  public WebElement getArticleImage() {
    return articleImage;
  }

  public List<WebElement> getSubscriptionLinkFreemium() {
    return subscriptionLinkFreemium;
  }

  public boolean hasImage() {
    try {
      return articleImage != null && articleImage.isDisplayed();
    } catch (Exception e) {
      return false;
    }
  }

}
