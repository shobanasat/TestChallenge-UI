package com.prevaj.qa.pages;

import com.prevaj.qa.core.DriverFactory;
import com.prevaj.qa.core.Config;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class CheckoutInfoPage {
  private final WebDriver d = DriverFactory.get();
  private final WebDriverWait wait =
      new WebDriverWait(d, Duration.ofSeconds(Integer.parseInt(Config.get("explicitWaitSec"))));

  private final By FIRST_NAME = By.id("first-name");
  private final By LAST_NAME  = By.id("last-name");
  private final By ZIP        = By.id("postal-code");
  private final By CONTINUE   = By.id("continue");

  /** Call after clicking the Cart "Checkout" button */
  public CheckoutInfoPage waitUntilLoaded() {
    // Optional but useful sanity check:
    // wait.until(ExpectedConditions.urlContains("checkout-step-one"));
    wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_NAME));
    return this;
  }

  public CheckoutInfoPage typeFirstName(String s){
    wait.until(ExpectedConditions.elementToBeClickable(FIRST_NAME)).sendKeys(s);
    return this;
  }
  public CheckoutInfoPage typeLastName(String s){
    wait.until(ExpectedConditions.elementToBeClickable(LAST_NAME)).sendKeys(s);
    return this;
  }
  public CheckoutInfoPage typePostalCode(String s){
    wait.until(ExpectedConditions.elementToBeClickable(ZIP)).sendKeys(s);
    return this;
  }
  public CheckoutOverviewPage continueNext(){
    wait.until(ExpectedConditions.elementToBeClickable(CONTINUE)).click();
    return new CheckoutOverviewPage().waitUntilLoaded();
  }
}