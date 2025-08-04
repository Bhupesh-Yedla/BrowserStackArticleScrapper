package org.browserstack.elpais.pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OpinionPage {

  public OpinionPage(WebDriver driver) {
    PageFactory.initElements(driver, this);
  }

  @FindBy(css = "article header h2 a")
  private List<WebElement> articleTitle;


  public List<WebElement> getArticleTitle() {
    return articleTitle;
  }


}
