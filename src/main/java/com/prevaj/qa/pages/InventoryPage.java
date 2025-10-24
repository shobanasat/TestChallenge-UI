package com.prevaj.qa.pages;

import com.prevaj.qa.core.DriverFactory;
import org.openqa.selenium.*;

public class InventoryPage {
  private final WebDriver d = DriverFactory.get();

  // ===== Static Locators =====
  private final By CART_BADGE = By.cssSelector(".shopping_cart_badge");
  private final By CART_CONTAINER = By.id("shopping_cart_container");

  // ===== Dynamic Locators =====
  private By addButton(String itemName) {
    // Button id convention in site is "add-to-cart-<kebab-case>"
    String kebab = itemName.toLowerCase().replaceAll("[^a-z0-9]+", "-");
    return By.id("add-to-cart-" + kebab);
  }

  // ===== Actions =====
  public InventoryPage addItem(String itemName) {
    d.findElement(addButton(itemName)).click();
    return this;
  }

  public int cartCount() {
    try {
      return Integer.parseInt(d.findElement(CART_BADGE).getText().trim());
    } catch (NoSuchElementException e) {
      return 0;
    }
  }

  public CartPage openCart() {
    d.findElement(CART_CONTAINER).click();
    return new CartPage();
  }
}
