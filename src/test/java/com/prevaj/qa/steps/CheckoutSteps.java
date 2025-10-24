package com.prevaj.qa.steps;

import io.cucumber.java.en.*;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;

import com.prevaj.qa.core.*;
import com.prevaj.qa.pages.*;
import com.prevaj.qa.util.Money;

import java.math.BigDecimal;
import java.util.*;

public class CheckoutSteps {

  private final TestContext ctx = new TestContext();
  private LoginPage loginPage;
  private InventoryPage inv;
  private CartPage cart;
  private CheckoutInfoPage info;
  private CheckoutOverviewPage overview;

  @Given("I am on the home page")
  public void i_am_on_home_page() {
    loginPage = new LoginPage().open();
  }

  @Given("I login in with the following details")
  public void login_with_table(io.cucumber.datatable.DataTable table) {
    List<Map<String,String>> rows = table.asMaps();
    Map<String,String> r = rows.get(0);
    inv = loginPage.login(r.get("userName"), r.get("Password"));
  }

  @Given("I add the following items to the basket")
  public void add_items(io.cucumber.datatable.DataTable table) {
    for (String item : table.asList()) inv.addItem(item);
  }

  @Given("I should see {int} items added to the shopping cart")
  public void verify_cart_count(int expected) {
    Assertions.assertThat(inv.cartCount())
      .as("Cart badge count").isEqualTo(expected);
  }

  @Given("I click on the shopping cart")
  public void click_cart() { cart = inv.openCart(); }

  @Given("I verify that the QTY count for each item should be {int}")
  public void verify_qty_each_item(int expectedQty) {
    Map<String,Integer> qtys = cart.qtyForAllItems();
    Assertions.assertThat(qtys.values())
      .allMatch(q -> q == expectedQty);
  }

  @Given("I remove the following item:")
  public void remove_item(io.cucumber.datatable.DataTable table) {
    for (String item : table.asList()) cart.remove(item);
  }

  @Given("I click on the CHECKOUT button")
  public void click_checkout() { info = cart.checkout(); }

  @Given("I type {string} for First Name")
  public void type_first(String s) { info.typeFirstName(s); }

  @Given("I type {string} for Last Name")
  public void type_last(String s) { info.typeLastName(s); }

  @Given("I type {string} for ZIP\\/Postal Code")
  public void type_zip(String s) { info.typePostalCode(s); }

  @When("I click on the CONTINUE button")
  public void click_continue() { overview = info.continueNext(); }

  @Then("Item total will be equal to the total of items on the list")
  public void item_total_equals_sum_of_line_items() {
    Map<String, BigDecimal> lines = overview.lineItems();
    BigDecimal computed = lines.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    BigDecimal displayed = overview.displayedItemTotal();

    // keep for tax step
    ctx.addToSubtotal(computed);

    Assertions.assertThat(displayed)
      .as("Displayed item total")
      .isEqualByComparingTo(computed);
  }

  @Then("a Tax rate of {int} % is applied to the total")
  public void tax_applied(int pct) {
    BigDecimal expectedTax = Money.pct(ctx.getComputedSubtotal(), pct);
    BigDecimal displayedTax = overview.displayedTax();
    Assertions.assertThat(displayedTax)
      .as("Displayed tax")
      .isEqualByComparingTo(expectedTax);
  }
}
