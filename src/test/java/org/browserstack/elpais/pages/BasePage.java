package org.browserstack.elpais.pages;

import java.time.Duration;
import java.util.List;
import org.browserstack.elpais.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

  private final WebDriver driver;
  private final WebDriverWait wait;

  public BasePage() {
    this.driver = DriverManager.getDriver();
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
  }

  public void clickElement(WebElement element) {
    try {
      wait.until(ExpectedConditions.elementToBeClickable(element));
      element.click();
    } catch (StaleElementReferenceException e) {
      System.out.println("Retrying click due to stale element");
      wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element)))
          .click();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public List<WebElement> waitForElementsVisible(By locator) {
    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    return driver.findElements(locator);
  }

  public void waitForElementVisible(By locator) {
    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  public void waitForPageToLoad() {
    wait.until(webDriver -> ((JavascriptExecutor) webDriver)
        .executeScript("return document.readyState").equals("complete"));
  }

  public void scrollToElement(WebElement element) {
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
  }
}