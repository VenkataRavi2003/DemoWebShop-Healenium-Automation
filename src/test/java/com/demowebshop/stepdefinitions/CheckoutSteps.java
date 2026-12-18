
package com.demowebshop.stepdefinitions;

import com.demowebshop.context.TestContext;
import com.demowebshop.pages.CheckoutPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private final TestContext testContext;
    private CheckoutPage checkoutPage;

    public CheckoutSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    private CheckoutPage getCheckoutPage() {
        if (checkoutPage == null) {
            checkoutPage = new CheckoutPage(testContext.getDriver());
        }
        return checkoutPage;
    }

    @When("the user continues the billing address")
    public void userContinuesBillingAddress() {
        getCheckoutPage().continueBillingAddress();
    }

    @When("the user selects in-store pickup")
    public void userSelectsInStorePickup() {
        getCheckoutPage().selectInStorePickup();
    }

    @When("the user continues the shipping address")
    public void userContinuesShippingAddress() {
        getCheckoutPage().continueShippingAddress();
    }

//    @When("the user selects Cash On Delivery")
//    public void userSelectsCashOnDelivery() {
//        getCheckoutPage().selectCashOnDelivery();
//    }

    @When("the user continues the payment method")
    public void userContinuesPaymentMethod() {
        getCheckoutPage().continuePaymentMethod();
    }

    @When("the user continues the payment information")
    public void userContinuesPaymentInformation() {
        getCheckoutPage().continuePaymentInformation();
    }

    @When("the user confirms the order")
    public void userConfirmsOrder() {
        getCheckoutPage().confirmOrder();
    }

    @Then("the order should be successfully processed")
    public void orderShouldBeSuccessfullyProcessed() {
        Assertions.assertEquals(
                "Your order has been successfully processed!",
                getCheckoutPage().getOrderSuccessMessage()
        );
    }

    @Then("an order number should be generated")
    public void orderNumberShouldBeGenerated() {
        Assertions.assertFalse(
                getCheckoutPage().getOrderNumber().isBlank(),
                "Order number was not generated"
        );
    }

}
