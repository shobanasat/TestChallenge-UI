package com.prevaj.qa.pages;

import com.prevaj.qa.core.DriverFactory;
import com.prevaj.qa.util.Money;
import java.math.BigDecimal;
import java.util.*;
import org.openqa.selenium.*;

public class CartPage {
  private final WebDriver d = DriverFactory.get();

  // ===== Locators =====
  private final By CART_ITEM = By.cssSelector(".cart_item");
  private final By ITEM_NAME = By.className("inventory_item_name");
  private final By ITEM_QTY = By.className("cart_quantity");
  private final By REMOVE_BUTTON_PREFIX = By.cssSelector("button[id^='remove-']");
  private final By CHECKOUT_BUTTON = By.id("checkout");

  // ===== Dynamic Locators =====
  private By cartItem(String itemName) {
    return By.xpath("//div[@class='cart_item']//div[@class='inventory_item_name' and text()='" 
                    + itemName + "']/ancestor::div[@class='cart_item']");
  }

  // ===== Actions =====
  public Map<String, Integer> qtyForAllItems() {
    Map<String,Integer> map = new LinkedHashMap<>();
    List<WebElement> items = d.findElements(CART_ITEM);
    for (WebElement it : items) {
      String name = it.findElement(ITEM_NAME).getText();
      int qty = Integer.parseInt(it.findElement(ITEM_QTY).getText().trim());
      map.put(name, qty);
    }
    return map;
  }

  public CartPage remove(String itemName) {
    WebElement item = d.findElement(cartItem(itemName));
    item.findElement(REMOVE_BUTTON_PREFIX).click();
    return this;
  }

  public CheckoutInfoPage checkout() {
    d.findElement(CHECKOUT_BUTTON).click();
    return new CheckoutInfoPage().waitUntilLoaded();
  }
}
