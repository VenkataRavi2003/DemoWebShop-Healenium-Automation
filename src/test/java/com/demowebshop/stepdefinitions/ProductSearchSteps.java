
package com.demowebshop.stepdefinitions;

import com.demowebshop.context.TestContext;
import com.demowebshop.pages.HomePage;
import com.demowebshop.pages.ProductSearchPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.junit.jupiter.api.Assertions;

public class ProductSearchSteps {

    private final TestContext testContext;
    private HomePage homePage;
    private ProductSearchPage productSearchPage;

    public ProductSearchSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("the user is on the Demo Web Shop homepage")
    public void userIsOnHomepage() {

        homePage = new HomePage(testContext.getDriver());

        Assertions.assertTrue(
                homePage.isLogoDisplayed(),
                "Demo Web Shop homepage is not displayed"
        );
    }

    @When("the user searches for product {string}")
    public void userSearchesForProduct(String productName) {

        homePage.searchProduct(productName);

        productSearchPage =
                new ProductSearchPage(testContext.getDriver());
    }

    @Then("the search results page should be displayed")
    public void searchResultsPageShouldBeDisplayed() {

        Assertions.assertEquals(
                "Search",
                productSearchPage.getSearchResultsHeading(),
                "Search results page heading does not match"
        );
    }

    @Then("the search results should contain products")
    public void searchResultsShouldContainProducts() {

        Assertions.assertTrue(
                productSearchPage.areSearchResultsDisplayed(),
                "No products were displayed for the search"
        );

        Assertions.assertTrue(
                productSearchPage.getSearchResultsCount() > 0,
                "Product search result count should be greater than zero"
        );
    }

    @Then("no products should be displayed")
    public void noProductsShouldBeDisplayed() {

        Assertions.assertTrue(
                productSearchPage.isNoResultsMessageDisplayed(),
                "No-results message was not displayed"
        );

        Assertions.assertEquals(
                "No products were found that matched your criteria.",
                productSearchPage.getNoResultsMessage().trim(),
                "Unexpected no-results message"
        );

        Assertions.assertEquals(
                0,
                productSearchPage.getSearchResultsCount(),
                "Products were displayed for an invalid search"
        );
    }
}
