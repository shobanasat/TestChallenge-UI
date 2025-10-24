package com.prevaj.qa.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Money {
  public static BigDecimal parseDollar(String s) {
    // "$29.99" -> 29.99
    return new BigDecimal(s.replace("$","").trim()).setScale(2, RoundingMode.HALF_UP);
  }
  public static BigDecimal pct(BigDecimal base, double percent) {
    return base.multiply(BigDecimal.valueOf(percent)).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
  }
}
