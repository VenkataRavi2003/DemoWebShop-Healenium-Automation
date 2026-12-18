
package com.demowebshop.stepdefinitions;

import com.demowebshop.context.TestContext;
import com.demowebshop.pages.ProductSearchPage;
import com.demowebshop.pages.ProductDetailsPage;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.junit.jupiter.api.Assertions;

public class ProductDetailsSteps {

    private final TestContext testContext;

    private ProductSearchPage productSearchPage;
    private ProductDetailsPage productDetailsPage;

    public ProductDetailsSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @When("the user opens the product {string}")
    public void userOpensProduct(String productName) {

        productSearchPage =
                new ProductSearchPage(testContext.getDriver());

        productSearchPage.openProduct(productName);

        productDetailsPage =
                new ProductDetailsPage(testContext.getDriver());
    }

    @Then("the product details page should be displayed")
    public void productDetailsPageShouldBeDisplayed() {

        Assertions.assertFalse(
                productDetailsPage.getProductName().isBlank(),
                "Product details page is not displayed"
        );
    }

    @Then("the product name should be {string}")
    public void productNameShouldBe(String expectedName) {

        Assertions.assertEquals(
                expectedName,
                productDetailsPage.getProductName()
        );
    }

    @Then("the product description should be displayed")
    public void productDescriptionShouldBeDisplayed() {

        Assertions.assertFalse(
                productDetailsPage.getShortDescription().isBlank(),
                "Product description is empty"
        );
    }

    @Then("the product price should be {string}")
    public void productPriceShouldBe(String expectedPrice) {

        Assertions.assertEquals(
                expectedPrice,
                productDetailsPage.getProductPrice()
        );
    }

    @Then("the product should be in stock")
    public void productShouldBeInStock() {

        Assertions.assertEquals(
                "In stock",
                productDetailsPage.getStockAvailability()
        );
    }

    @Then("the product image should be displayed")
    public void productImageShouldBeDisplayed() {

        Assertions.assertTrue(
                productDetailsPage.isProductImageDisplayed(),
                "Product image is not displayed"
        );
    }

    @When("the user adds the product to the cart")
    public void userAddsProductToCart() {
        productDetailsPage.addProductToCart();
    }

    @Then("the product should be added to the cart successfully")
    public void productShouldBeAddedToCartSuccessfully() {

        Assertions.assertEquals(
                "The product has been added to your shopping cart",
                productDetailsPage.getAddToCartSuccessMessage()
        );
    }

    @Then("the cart should contain {int} item")
    public void cartShouldContainItems(int expectedCount) {

        Assertions.assertEquals(
                expectedCount,
                productDetailsPage.getCartItemCount()
        );
    }

}
