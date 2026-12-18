
package com.demowebshop.stepdefinitions;

import com.demowebshop.context.TestContext;
import com.demowebshop.pages.HomePage;
import com.demowebshop.utilities.ConfigReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class HomePageSteps {

    private final TestContext testContext;
    private HomePage homePage;

    // Constructor injection
    public HomePageSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("user launches the Demo Web Shop application")
    public void userLaunchesTheDemoWebShopApplication() {
        homePage = new HomePage(testContext.getDriver());
    }

    @When("user opens the homepage")
    public void userOpensTheHomepage() {
        ConfigReader configReader = new ConfigReader();
        String url = configReader.getProperty("baseUrl");
        homePage.navigateTo(url);
    }

    @Then("homepage title should be {string}")
    public void homepageTitleShouldBe(String expectedTitle) {

        String actualTitle = homePage.getPageTitle();

        System.out.println("Actual Page Title: " + actualTitle);

        if (!expectedTitle.equals(actualTitle)) {
            throw new AssertionError(
                    "Expected title: " + expectedTitle
                            + " but found: " + actualTitle
            );
        }

        System.out.println("Homepage title verification passed!");
    }

    @Then("homepage logo should be displayed")
    public void homepageLogoShouldBeDisplayed() {

        boolean isLogoDisplayed = homePage.isLogoDisplayed();

        System.out.println("Homepage Logo Displayed: " + isLogoDisplayed);

        if (!isLogoDisplayed) {
            throw new AssertionError("Homepage logo is not displayed!");
        }

        System.out.println("Homepage logo verification passed!");
    }

    // Temporary step for red-highlighting validation
    @Then("homepage logo should not be displayed")
    public void homepageLogoShouldNotBeDisplayed() {
        homePage.verifyLogoIsNotDisplayed();
    }
}
