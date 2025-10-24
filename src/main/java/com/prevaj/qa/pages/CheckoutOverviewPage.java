package com.prevaj.qa.pages;

import com.prevaj.qa.core.Config;
import com.prevaj.qa.core.DriverFactory;
import com.prevaj.qa.util.Money;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

public class CheckoutOverviewPage {
  private final WebDriver d = DriverFactory.get();
  private final WebDriverWait wait =
      new WebDriverWait(d, Duration.ofSeconds(Integer.parseInt(
          Config.get("explicitWaitSec") != null ? Config.get("explicitWaitSec") : "10")));

  private final By SUBTOTAL = By.cssSelector(".summary_subtotal_label");
  private final By TAX      = By.cssSelector(".summary_tax_label");
  private final By CART_ITM = By.cssSelector(".cart_item");

  /** call right after landing on overview */
  public CheckoutOverviewPage waitUntilLoaded() {
    // Either of these is fine; keep both for robustness.
    wait.until(ExpectedConditions.urlContains("checkout-step-two"));
    wait.until(ExpectedConditions.visibilityOfElementLocated(SUBTOTAL));
    return this;
  }

  public BigDecimal displayedItemTotal() {
    String txt = wait.until(ExpectedConditions.visibilityOfElementLocated(SUBTOTAL)).getText();
    String dollars = txt.split(":")[1].trim();
    return Money.parseDollar(dollars);
  }

  public BigDecimal displayedTax() {
    String txt = wait.until(ExpectedConditions.visibilityOfElementLocated(TAX)).getText();
    String dollars = txt.split(":")[1].trim();
    return Money.parseDollar(dollars);
  }

  public Map<String, BigDecimal> lineItems() {
    Map<String, BigDecimal> map = new LinkedHashMap<>();
    List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(CART_ITM));
    for (WebElement it : items) {
      String name  = it.findElement(By.className("inventory_item_name")).getText();
      String price = it.findElement(By.className("inventory_item_price")).getText();
      map.put(name, Money.parseDollar(price));
    }
    return map;
  }
}