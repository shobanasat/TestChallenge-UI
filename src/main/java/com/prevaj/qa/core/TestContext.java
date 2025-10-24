package com.prevaj.qa.core;

import java.math.BigDecimal;

public class TestContext {
  private BigDecimal computedSubtotal = BigDecimal.ZERO;
  public BigDecimal getComputedSubtotal() { return computedSubtotal; }
  public void addToSubtotal(BigDecimal price) { computedSubtotal = computedSubtotal.add(price); }
}
