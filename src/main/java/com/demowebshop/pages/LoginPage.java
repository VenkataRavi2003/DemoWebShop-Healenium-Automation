package com.demowebshop.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Login elements
    @FindBy(id = "Email")
    private WebElement emailField;

    @FindBy(id = "Password")
    private WebElement passwordField;

    @FindBy(css = "input.login-button")
    private WebElement loginButton;

    @FindBy(css = ".validation-summary-errors")
    private WebElement loginErrorMessage;

    @FindBy(linkText = "Log out")
    private WebElement logoutLink;

    // Login actions
    public void enterEmail(String email) {
        enterText(emailField, email);
    }

    public void enterPassword(String password) {
        enterText(passwordField, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    // Validation
    public String getLoginErrorMessage() {
        return getText(loginErrorMessage);
    }

    public boolean isLogoutLinkDisplayed() {
        return isElementDisplayed(logoutLink);
    }
}
