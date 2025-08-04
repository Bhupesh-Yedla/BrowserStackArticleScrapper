package org.browserstack.elpais;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.browserstack.elpais.utils.DriverManager;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

@CucumberOptions(plugin =
    {"pretty", "html:target/cucumber/report.html"},
    glue = {"org.browserstack.elpais.glue", "org.browserstack.elpais.hooks"},
    features = "classpath:org/browserstack/elpais/features")
public class RunCucumberTests extends AbstractTestNGCucumberTests {

  @Parameters({"browserName", "browserVersion", "os", "osVersion", "device", "realMobile"})
  @BeforeClass(alwaysRun = true)
  public void setupSuite(String browserName,
      String browserVersion,
      String os,
      String osVersion,
      @Optional("") String device,
      @Optional("") String realMobile) {

    if (!device.isEmpty() && !realMobile.isEmpty()) {
      DriverManager.setMobileTestParams(browserName, browserVersion, os, osVersion, device,
          realMobile);
    } else {
      DriverManager.setTestParams(browserName, browserVersion, os, osVersion);
    }
    System.out.printf("Starting test on: %s %s - %s %s%n",
        browserName, browserVersion, os, osVersion);
  }
}