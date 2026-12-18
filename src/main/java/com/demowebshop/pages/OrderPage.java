
package com.demowebshop.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrderPage extends BasePage {

    public OrderPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // My Orders Page

    @FindBy(css = ".page-title h1")
    private WebElement ordersPageHeading;

    @FindBy(css = ".order-list .order-item")
    private List<WebElement> orderItems;

    @FindBy(css = ".order-item .title strong")
    private List<WebElement> orderNumbers;

    @FindBy(css = ".order-item .order-details-button")
    private List<WebElement> orderDetailsButtons;

    // Order Details Page

    @FindBy(css = ".order-overview .order-number strong")
    private WebElement orderDetailsNumber;

    // Methods

    public boolean isOrdersPageDisplayed() {
        return isElementDisplayed(ordersPageHeading);
    }

    public String getLatestOrderNumber() {
        return getText(orderNumbers.get(0))
                .replace("Order Number:", "")
                .trim();
    }

    public boolean isOrderDisplayed() {
        return !orderItems.isEmpty();
    }

    public void openLatestOrderDetails() {
        click(orderDetailsButtons.get(0));
    }

    public String getOrderDetailsNumber() {
        return getText(orderDetailsNumber)
                .replaceAll("[^0-9]", "")
                .trim();
    }
}
