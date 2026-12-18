
package com.demowebshop.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage extends BasePage {

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "h1[itemprop='name']")
    private WebElement productName;

    @FindBy(css = "div.short-description")
    private WebElement shortDescription;

    @FindBy(css = "div.stock span.value")
    private WebElement stockAvailability;

    @FindBy(css = "span[itemprop='price']")
    private WebElement productPrice;

    @FindBy(className = "old-product-price")
    private WebElement oldPrice;

    @FindBy(css = "input[id^='add-to-cart-button-']")
    private WebElement addToCartButton;

    @FindBy(css = "input[id^='addtocart_'][id$='_EnteredQuantity']")
    private WebElement quantityInput;

    @FindBy(css = "img[id^='main-product-img-']")
    private WebElement productImage;

    @FindBy(css = "#bar-notification.success p.content")
    private WebElement addToCartSuccessMessage;

    @FindBy(css = "#topcartlink .cart-qty")
    private WebElement cartItemCount;

    public String getProductName() {
        return getText(productName);
    }

    public String getShortDescription() {
        return getText(shortDescription);
    }

    public String getStockAvailability() {
        return getText(stockAvailability);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getOldPrice() {
        return getText(oldPrice);
    }

    public boolean isProductImageDisplayed() {
        return isElementDisplayed(productImage);
    }

    public void addProductToCart() {
        click(addToCartButton);
    }

    public String getAddToCartSuccessMessage() {
        return waitUtils
                .waitForElementVisible(addToCartSuccessMessage)
                .getText()
                .trim();
    }

    public int getCartItemCount() {
        String count = getText(cartItemCount)
                .replace("(", "")
                .replace(")", "")
                .trim();

        return Integer.parseInt(count);
    }
}
