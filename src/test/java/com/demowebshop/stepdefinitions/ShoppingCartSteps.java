
package com.demowebshop.stepdefinitions;

import com.demowebshop.context.TestContext;
import com.demowebshop.pages.ShoppingCartPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;


public class ShoppingCartSteps {

    private final TestContext testContext;
    private ShoppingCartPage shoppingCartPage;


    public ShoppingCartSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Then("the shopping cart page should display the product {string}")
    public void shoppingCartShouldDisplayProduct(String expectedProductName) {

        shoppingCartPage =
                new ShoppingCartPage(testContext.getDriver());

        Assertions.assertTrue(
                shoppingCartPage.isProductDisplayed(),
                "Shopping cart product is not displayed"
        );

        Assertions.assertEquals(
                expectedProductName,
                shoppingCartPage.getProductName()
        );
    }
    @When("the user opens the shopping cart")
    public void userOpensShoppingCart() {
        shoppingCartPage =
                new ShoppingCartPage(testContext.getDriver());

        shoppingCartPage.openShoppingCart();
    }
    @Then("the product quantity should be {string}")
    public void productQuantityShouldBe(String expectedQuantity) {

        Assertions.assertEquals(
                expectedQuantity,
                shoppingCartPage.getProductQuantity()
        );
    }

    @When("the user updates the product quantity to {string}")
    public void userUpdatesProductQuantity(String quantity) {
        shoppingCartPage.updateProductQuantity(quantity);
    }

    @Then("the product subtotal should be {string}")
    public void productSubtotalShouldBe(String expectedSubtotal) {

        Assertions.assertEquals(
                expectedSubtotal,
                shoppingCartPage.getProductSubtotal()
        );
    }

    @When("the user removes the product from the cart")
    public void userRemovesProductFromCart() {
        shoppingCartPage.removeProductFromCart();
    }

    @Then("the shopping cart should be empty")
    public void shoppingCartShouldBeEmpty() {
        Assertions.assertTrue(
                shoppingCartPage.isCartEmpty(),
                "Shopping cart is not empty"
        );
    }

    @When("the user clicks continue shopping")
    public void userClicksContinueShopping() {
        shoppingCartPage.continueShopping();
    }
    @When("the user proceeds to checkout")
    public void userProceedsToCheckout() {
        shoppingCartPage.proceedToCheckout();
    }

    @When("the user accepts the terms of service")
    public void userAcceptsTermsOfService() {
        shoppingCartPage.acceptTermsOfService();
    }


}
