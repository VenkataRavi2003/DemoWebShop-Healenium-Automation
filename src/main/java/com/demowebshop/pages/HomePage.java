
package com.demowebshop.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Locators using PageFactory

    @FindBy(className = "header-logo")
    private WebElement homePageLogo;

    @FindBy(id = "small-searchterms")
    private WebElement searchBox;

    @FindBy(css = "input.button-1.search-box-button")
    private WebElement searchButton;

    // Verify homepage logo
    public boolean isLogoDisplayed() {
        return isElementDisplayed(homePageLogo);
    }
    // Temporary verification to test red highlighting
    public void verifyLogoIsNotDisplayed() {
        boolean isDisplayed = isElementDisplayed(homePageLogo);

        if (isDisplayed) {
            trackElementForFailure(homePageLogo);

            throw new AssertionError(
                    "Expected homepage logo not to be displayed, but it was displayed."
            );
        }
    }

    // Search for a product
    public void searchProduct(String productName) {
        enterText(searchBox, productName);
        click(searchButton);
    }
}
