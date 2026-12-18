package com.demowebshop.stepdefinitions;
import com.demowebshop.context.TestContext;
import com.demowebshop.pages.RegisterPage;
import com.demowebshop.utilities.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class RegisterSteps {

    private final TestContext testContext;
    private RegisterPage registerPage;

    public RegisterSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("the user is on the registration page")
    public void userIsOnTheRegistrationPage() {

        ConfigReader configReader = new ConfigReader();

        String url = configReader.getProperty("baseUrl") + "register";

        registerPage = new RegisterPage(testContext.getDriver());
        registerPage.navigateTo(url);
    }

    @When("the user registers with valid details")
    public void userRegistersWithValidDetails() {

        String email = "ravi" + System.currentTimeMillis() + "@example.com";

        registerPage.selectGender("male");

        registerPage.enterPersonalDetails(
                "Ravi",
                "Yerragadda",
                email
        );

        registerPage.enterPasswordDetails(
                "Test@123",
                "Test@123"
        );

        registerPage.clickRegister();
    }

    @Then("the registration should be successful")
    public void registrationShouldBeSuccessful() {

        String actualMessage =
                registerPage.getRegistrationSuccessMessage();

        if (!actualMessage.contains("Your registration completed")) {
            throw new AssertionError(
                    "Registration failed. Actual message: " + actualMessage
            );
        }

        System.out.println("Registration successful!");
    }

    @When("the user registers with an already registered email")
    public void userRegistersWithAnAlreadyRegisteredEmail() {

        registerPage.selectGender("male");

        registerPage.enterPersonalDetails(
                "Ravi",
                "Yerragadda",
                "johnny21@gmail.com"
        );

        registerPage.enterPasswordDetails(
                "Test@123",
                "Test@123"
        );

        registerPage.clickRegister();
    }

    @Then("the registration should display an email already exists message")
    public void registrationShouldDisplayAnEmailAlreadyExistsMessage() {

        String actualMessage =
                registerPage.getRegistrationErrorMessage();

        if (!actualMessage.contains("The specified email already exists")) {
            throw new AssertionError(
                    "Expected duplicate email error, but found: " + actualMessage
            );
        }

        System.out.println("Duplicate email validation verified!");
    }
}
