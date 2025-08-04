package org.browserstack.elpais.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import java.net.MalformedURLException;
import org.browserstack.elpais.utils.DriverManager;

public class Hooks {

  @Before
  public void setup() throws MalformedURLException {
    DriverManager.initDriver();
  }

  @After
  public void tearDown() throws Exception {
    DriverManager.quitDriver();
  }
}
