package com.prevaj.qa.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class DriverFactory {
  private static final ThreadLocal<WebDriver> TL = new ThreadLocal<>();

  public static WebDriver get() {
    if (TL.get() == null) {
      WebDriverManager.chromedriver().setup();

      // 1) Fresh, isolated Chrome profile every run
      Path tmpProfile;
      try {
        tmpProfile = Files.createTempDirectory("selenium-chrome-profile");
      } catch (Exception e) {
        throw new RuntimeException("Cannot create temp profile dir", e);
      }

      // 2) Disable password manager + leak detection + popups
      Map<String, Object> prefs = new HashMap<>();
      prefs.put("credentials_enable_service", false);
      prefs.put("profile.password_manager_enabled", false);
      prefs.put("autofill.profile_enabled", false);
      prefs.put("autofill.credit_card_enabled", false);
      prefs.put("profile.default_content_setting_values.notifications", 2); // block site notifications

      ChromeOptions opts = new ChromeOptions();
      opts.setExperimentalOption("prefs", prefs);

      // Kill all the nags (works reliably on current Chrome)
      opts.addArguments(
    		    "--incognito",                         // no saved state
    		    "--password-store=basic",              // avoid Google Password Manager
    		    "--no-first-run",
    		    "--no-default-browser-check",
    		    "--disable-save-password-bubble",
    		    "--disable-notifications",
    		    "--disable-popup-blocking",
    		    "--disable-features=" +
    		        "PasswordLeakDetection," +
    		        "PasswordCheck," +
    		        "PasswordReuseDetection," +
    		        "PasswordProtectionForSignedInUsers," +
    		        "AutofillKeychainIntegration," +
    		        "WinHello," +
    		        "NotificationTriggers," +
    		        "ChromeWhatsNewUI," +
    		        "SafetyTipUI",
    		    "--user-data-dir=" + tmpProfile.toAbsolutePath(),
    		    "--window-size=1440,900"
      );

      // headless toggle (optional)
      if ("true".equalsIgnoreCase(System.getProperty("headless", System.getProperty("HEADLESS", "false")))) {
        opts.addArguments("--headless=new");
      }

      // (Optional) hide "Chrome is being controlled…" banner
      opts.setExperimentalOption("excludeSwitches", List.of("enable-automation", "enable-logging"));
      opts.setExperimentalOption("useAutomationExtension", false);

      TL.set(new ChromeDriver(opts));
    }
    return TL.get();
  }

  public static void quit() {
    WebDriver d = TL.get();
    if (d != null) {
      d.quit();
      TL.remove();
    }
  }
}