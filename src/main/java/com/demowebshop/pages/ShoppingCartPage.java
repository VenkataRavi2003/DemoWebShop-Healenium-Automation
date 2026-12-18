
package com.demowebshop.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage extends BasePage {

    public ShoppingCartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "tr.cart-item-row")
    private WebElement cartItemRow;

    @FindBy(css = "tr.cart-item-row .product-name")
    private WebElement productName;

    @FindBy(css = "tr.cart-item-row .qty-input")
    private WebElement quantityInput;

    @FindBy(css = "tr.cart-item-row .product-subtotal")
    private WebElement productSubtotal;

    @FindBy(css = "#topcartlink a.ico-cart")
    private WebElement shoppingCartLink;

    @FindBy(css = "input[name='removefromcart']")
    private WebElement removeCheckbox;

    @FindBy(css = "input[name='updatecart']")
    private WebElement updateCartButton;

    @FindBy(css = "input[name='continueshopping']")
    private WebElement continueShoppingButton;

    @FindBy(css = "div.order-summary-content")
    private WebElement cartContent;
    @FindBy(name = "termsofservice")
    private WebElement termsOfServiceCheckbox;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public boolean isProductDisplayed() {
        return isElementDisplayed(cartItemRow);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductQuantity() {
        return quantityInput.getAttribute("value");
    }

    public String getProductSubtotal() {
        return getText(productSubtotal);
    }

    public void updateProductQuantity(String quantity) {
        enterText(quantityInput, quantity);
        click(updateCartButton);
    }

    public void removeProductFromCart() {
        click(removeCheckbox);
        click(updateCartButton);
    }

    public void continueShopping() {
        click(continueShoppingButton);
    }

    public boolean isCartEmpty() {
        return waitUtils.waitForElementVisible(cartContent)
                .getText()
                .contains("Your Shopping Cart is empty!");
    }


    public void openShoppingCart() {
        click(shoppingCartLink);
    }
    public void acceptTermsOfService() {
        if (!termsOfServiceCheckbox.isSelected()) {
            click(termsOfServiceCheckbox);
        }
    }

    public void proceedToCheckout() {
        click(checkoutButton);
    }
}
