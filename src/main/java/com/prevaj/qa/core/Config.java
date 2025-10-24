package com.prevaj.qa.core;

import java.io.InputStream;
import java.util.Properties;

public class Config {
  private static final Properties PROPS = new Properties();
  static {
    try (InputStream in = Config.class.getClassLoader()
      .getResourceAsStream("config/ui.properties")) {
      PROPS.load(in);
    } catch (Exception e) {
      throw new RuntimeException("Cannot load ui.properties", e);
    }
  }
  public static String get(String key) { return System.getProperty(key, PROPS.getProperty(key)); }
}