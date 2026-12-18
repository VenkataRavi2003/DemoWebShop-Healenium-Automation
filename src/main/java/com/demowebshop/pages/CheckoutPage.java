
package com.demowebshop.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Billing Address
    @FindBy(css = "#billing-buttons-container input")
    private WebElement billingContinueButton;

    @FindBy(id = "PickUpInStore")
    private WebElement inStorePickupCheckbox;

    @FindBy(css = "#shipping-buttons-container input")
    private WebElement shippingContinueButton;

//    // Payment Method
//    @FindBy(id = "paymentmethod_0")
//    private WebElement cashOnDeliveryRadio;

    @FindBy(css = ".payment-method-next-step-button")
    private WebElement paymentMethodContinueButton;

    // Payment Information
    @FindBy(css = ".payment-info-next-step-button")
    private WebElement paymentInfoContinueButton;

    // Confirm Order
    @FindBy(css = ".confirm-order-next-step-button")
    private WebElement confirmOrderButton;

    // Order Confirmation
    @FindBy(css = ".section.order-completed .title strong")
    private WebElement orderSuccessMessage;

    @FindBy(css = ".section.order-completed ul.details li:first-child")
    private WebElement orderNumber;

    public void continueBillingAddress() {
        click(billingContinueButton);
    }

    public void selectInStorePickup() {

        WebElement pickupCheckbox =
                waitUtils.waitForElementClickable(inStorePickupCheckbox);

        if (!pickupCheckbox.isSelected()) {
            click(pickupCheckbox);
        }
    }

    public void continueShippingAddress() {
        click(shippingContinueButton);
    }

//    public void selectCashOnDelivery() {
//        if (!cashOnDeliveryRadio.isSelected()) {
//            click(cashOnDeliveryRadio);
//        }
//    }

    public void continuePaymentMethod() {
        click(paymentMethodContinueButton);
    }

    public void continuePaymentInformation() {
        click(paymentInfoContinueButton);
    }

    public void confirmOrder() {
        click(confirmOrderButton);
    }

    public String getOrderSuccessMessage() {
        return waitUtils.waitForElementVisible(orderSuccessMessage)
                .getText();
    }

    public String getOrderNumber() {
        return waitUtils.waitForElementVisible(orderNumber)
                .getText()
                .replace("Order number:", "")
                .trim();
    }
}
