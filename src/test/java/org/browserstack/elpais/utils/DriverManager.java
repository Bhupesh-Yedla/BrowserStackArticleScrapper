package org.browserstack.elpais.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DriverManager {

  private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

  private static final ThreadLocal<String> browserName = new ThreadLocal<>();
  private static final ThreadLocal<String> browserVersion = new ThreadLocal<>();
  private static final ThreadLocal<String> osName = new ThreadLocal<>();
  private static final ThreadLocal<String> osVersion = new ThreadLocal<>();
  private static final ThreadLocal<String> device = new ThreadLocal<>();
  private static final ThreadLocal<String> realMobile = new ThreadLocal<>();

  public static void setTestParams(String browser, String browserVer, String os, String osVer) {
    browserName.set(browser);
    browserVersion.set(browserVer);
    osName.set(os);
    osVersion.set(osVer);
    System.setProperty("executionEnv", "remote");
  }

  public static void setMobileTestParams(String browser, String browserVer, String os, String osVer,
      String deviceName, String isRealMobile) {
    browserName.set(browser);
    browserVersion.set(browserVer);
    osName.set(os);
    osVersion.set(osVer);
    device.set(deviceName);
    realMobile.set(isRealMobile);
    System.setProperty("executionEnv", "remote");
  }

  public static void initDriver() throws MalformedURLException {
    String env = System.getProperty("executionEnv", "local");

    if (env.equalsIgnoreCase("remote")) {
      MutableCapabilities capabilities = new MutableCapabilities();
      capabilities.setCapability("browserName", browserName.get());
      capabilities.setCapability("browserVersion", browserVersion.get());

      HashMap<String, Object> browserstackOptions = new HashMap<>();
      browserstackOptions.put("userName", "bhupeshyedla1");
      browserstackOptions.put("accessKey", "5pgqvXQyzonqiqkPUUJe");
      browserstackOptions.put("projectName", "BrowserStack Cross browser");
      browserstackOptions.put("buildName", "browserstack-build-final");
      browserstackOptions.put("sessionName", "Cross-browser run");

      if (device.get() != null && realMobile.get() != null) {
        browserstackOptions.put("deviceName", device.get());
        browserstackOptions.put("osVersion", osVersion.get());
        browserstackOptions.put("realMobile", Boolean.parseBoolean(realMobile.get()));
        capabilities.setCapability("bstack:options", browserstackOptions);
      } else {
        browserstackOptions.put("os", osName.get());
        browserstackOptions.put("osVersion", osVersion.get());
        capabilities.setCapability("bstack:options", browserstackOptions);
      }

      RemoteWebDriver remoteWebDriver = new RemoteWebDriver(
          new URL("https://hub-cloud.browserstack.com/wd/hub"), capabilities
      );

      remoteWebDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      remoteWebDriver.manage().window().maximize();
      driver.set(remoteWebDriver);
    } else {
      WebDriverManager.chromedriver().setup();
      WebDriver webDriver = new ChromeDriver();
      webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      webDriver.manage().window().maximize();
      driver.set(webDriver);
    }
  }

  public static WebDriver getDriver() {
    return driver.get();
  }

  public static void quitDriver() {
    if (driver.get() != null) {
      driver.get().quit();
      driver.remove();
    }
  }
}