
package com.demowebshop.stepdefinitions;

import com.demowebshop.context.TestContext;
import com.demowebshop.pages.OrderPage;
import com.demowebshop.utilities.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.junit.jupiter.api.Assertions;

public class OrderSteps {

    private final TestContext testContext;
    private OrderPage orderPage;

    private String latestOrderNumber;

    public OrderSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    private OrderPage getOrderPage() {
        if (orderPage == null) {
            orderPage = new OrderPage(testContext.getDriver());
        }
        return orderPage;
    }

    @Given("the user is on the My Orders page")
    public void userIsOnMyOrdersPage() {

        testContext.getDriver().get(
                new ConfigReader().getProperty("baseUrl") + "customer/orders"
        );

        Assertions.assertTrue(
                getOrderPage().isOrdersPageDisplayed(),
                "My Orders page is not displayed"
        );
    }

    @Then("the order history should be displayed")
    public void orderHistoryShouldBeDisplayed() {

        Assertions.assertTrue(
                getOrderPage().isOrderDisplayed(),
                "No orders are displayed in order history"
        );
    }

    @When("the user captures the latest order number")
    public void userCapturesLatestOrderNumber() {

        latestOrderNumber =
                getOrderPage().getLatestOrderNumber();

        Assertions.assertFalse(
                latestOrderNumber.isBlank(),
                "Latest order number is empty"
        );
    }

    @When("the user opens the latest order details")
    public void userOpensLatestOrderDetails() {

        getOrderPage().openLatestOrderDetails();
    }

    @Then("the order details should match the latest order")
    public void orderDetailsShouldMatchLatestOrder() {

        String orderDetailsNumber =
                getOrderPage().getOrderDetailsNumber();

        Assertions.assertEquals(
                latestOrderNumber,
                orderDetailsNumber,
                "Order number does not match between order history and order details"
        );
    }
}
