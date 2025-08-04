package org.browserstack.elpais.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage {
  private final WebDriver driver;
  public MainPage(WebDriver driver) {
    this.driver = driver;
    PageFactory.initElements(driver, this);
  }

  @FindBy(css = ".ep_i")
  private WebElement elpaisLogo;

  @FindBy(css = "html")
  private WebElement html;

  @FindBy(xpath = "(//a[text()='Opinión'])[1]")
  private WebElement opinion;

  By acceptButton = By.xpath("//button/span[text()='Accept']");

  public WebElement getElpaisLogo() {
    return elpaisLogo;
  }

  public WebElement getHtml() {
    return html;
  }

  public WebElement getOpinion() {
    return opinion;
  }

  public List<WebElement> getAcceptButton() {
    return driver.findElements(acceptButton);
  }
}
