package com.prevaj.qa.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import io.cucumber.java.Scenario;
import com.prevaj.qa.core.DriverFactory;

public class Hooks {
  @Before
  public void before(){ /* lazy driver init happens in pages */ }

  @After
  public void after(Scenario sc) {
    if (sc.isFailed()) {
      byte[] shot = ((TakesScreenshot)DriverFactory.get()).getScreenshotAs(OutputType.BYTES);
      sc.attach(shot, "image/png", "failure.png");
    }
    DriverFactory.quit();
  }
}
