
package com.demowebshop.stepdefinitions;

import com.demowebshop.context.TestContext;
import com.demowebshop.pages.LoginPage;
import com.demowebshop.utilities.ConfigReader;
import com.demowebshop.utilities.CredentialReader;
import com.demowebshop.utilities.LoggerUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.apache.logging.log4j.Logger;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    private static final Logger logger =
            LoggerUtils.getLogger(LoginSteps.class);

    private final TestContext testContext;
    private LoginPage loginPage;

    public LoginSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {

        logger.info("Navigating to login page");

        String baseUrl = new ConfigReader().getProperty("baseUrl");

        loginPage = new LoginPage(testContext.getDriver());
        loginPage.navigateTo(baseUrl + "login");

        logger.info("Login page opened successfully");
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {

        logger.info("Attempting login with valid credentials");

        String email =
                CredentialReader.getCredential("TEST_USER_EMAIL");

        String password =
                CredentialReader.getCredential("TEST_USER_PASSWORD");

        loginPage.login(email, password);

        logger.info("Login form submitted");
    }

    @Then("the user should be logged in successfully")
    public void theUserShouldBeLoggedInSuccessfully() {

        assertTrue(
                loginPage.isLogoutLinkDisplayed(),
                "Logout link should be displayed after successful login"
        );

        logger.info("User logged in successfully");
    }

    @When("the user logs in with an invalid password")
    public void theUserLogsInWithAnInvalidPassword() {

        logger.info("Attempting login with an invalid password");

        String email =
                CredentialReader.getCredential("TEST_USER_EMAIL");

        String password =
                CredentialReader.getCredential("INVALID_USER_PASSWORD");

        loginPage.login(email, password);

        logger.info("Invalid login form submitted");
    }

    @When("the user logs in with an unregistered email")
    public void theUserLogsInWithAnUnregisteredEmail() {

        logger.info("Attempting login with an unregistered email");

        String email =
                CredentialReader.getCredential("INVALID_USER_EMAIL");

        String password =
                CredentialReader.getCredential("INVALID_USER_PASSWORD");

        loginPage.login(email, password);

        logger.info("Unregistered email login form submitted");
    }

    @Then("the login should display an error message")
    public void theLoginShouldDisplayAnErrorMessage() {

        String errorMessage = loginPage.getLoginErrorMessage();

        assertFalse(
                errorMessage.isBlank(),
                "Login error message should be displayed"
        );

        logger.info("Login error message verified successfully");
    }
}
