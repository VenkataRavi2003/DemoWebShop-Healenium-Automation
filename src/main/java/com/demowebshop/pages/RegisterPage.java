
package com.demowebshop.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage extends BasePage {

    public RegisterPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Gender
    @FindBy(id = "gender-male")
    private WebElement maleRadioButton;

    @FindBy(id = "gender-female")
    private WebElement femaleRadioButton;

    // Personal details
    @FindBy(id = "FirstName")
    private WebElement firstNameField;

    @FindBy(id = "LastName")
    private WebElement lastNameField;

    @FindBy(id = "Email")
    private WebElement emailField;

    // Password details
    @FindBy(id = "Password")
    private WebElement passwordField;

    @FindBy(id = "ConfirmPassword")
    private WebElement confirmPasswordField;

    // Register button
    @FindBy(id = "register-button")
    private WebElement registerButton;

    // Registration result elements
    @FindBy(css = ".registration-result-page .result")
    private WebElement registrationSuccessMessage;

    @FindBy(css = "input.register-continue-button")
    private WebElement continueButton;

    @FindBy(css = ".message-error li")
    private WebElement registrationErrorMessage;

    // Registration actions
    public void selectGender(String gender) {
        if (gender == null) {
            throw new IllegalArgumentException("Gender cannot be null");
        }

        if (gender.equalsIgnoreCase("male")) {
            click(maleRadioButton);
        } else if (gender.equalsIgnoreCase("female")) {
            click(femaleRadioButton);
        } else {
            throw new IllegalArgumentException("Invalid gender: " + gender);
        }
    }

    public void enterPersonalDetails(
            String firstName, String lastName, String email) {

        enterText(firstNameField, firstName);
        enterText(lastNameField, lastName);
        enterText(emailField, email);
    }

    public void enterPasswordDetails(String password, String confirmPassword) {
        enterText(passwordField, password);
        enterText(confirmPasswordField, confirmPassword);
    }

    public void clickRegister() {
        click(registerButton);
    }
    // Verify successful registration
    public String getRegistrationSuccessMessage() {
        return waitUtils.waitForElementVisible(
                registrationSuccessMessage
        ).getText();
    }

    // Click Continue button
    public void clickContinue() {
        waitUtils.waitForElementClickable(
                continueButton
        ).click();
    }
    public String getRegistrationErrorMessage() {
        return waitUtils.waitForElementVisible(
                registrationErrorMessage
        ).getText();
    }
}
