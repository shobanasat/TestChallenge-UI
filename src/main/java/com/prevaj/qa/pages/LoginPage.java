package com.prevaj.qa.pages;

import com.prevaj.qa.core.Config;
import com.prevaj.qa.core.DriverFactory;
import org.openqa.selenium.*;

public class LoginPage {
  private final WebDriver d = DriverFactory.get();
  private final By USERNAME = By.id("user-name");
  private final By PASSWORD = By.id("password");
  private final By LOGINBTN = By.id("login-button");

  public LoginPage open() {
    d.get(Config.get("baseUrl"));
    return this;
  }

  public InventoryPage login(String user, String pass) {
    d.findElement(USERNAME).sendKeys(user);
    d.findElement(PASSWORD).sendKeys(pass);
    d.findElement(LOGINBTN).click();
    return new InventoryPage();
  }
}