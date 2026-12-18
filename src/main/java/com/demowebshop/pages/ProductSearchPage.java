
package com.demowebshop.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ProductSearchPage extends BasePage {

    public ProductSearchPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "div.page-title h1")
    private WebElement searchResultsHeading;

    @FindBy(css = "div.search-results")
    private WebElement searchResultsContainer;

    @FindBy(css = "div.product-grid .product-item")
    private List<WebElement> searchResults;

    @FindBy(css = "div.product-item .details h2 a")
    private List<WebElement> productNames;

    @FindBy(css = "strong.result")
    private WebElement noResultsMessage;

    public String getSearchResultsHeading() {
        return getText(searchResultsHeading);
    }

    public int getSearchResultsCount() {
        return searchResults.size();
    }

    public boolean areSearchResultsDisplayed() {
        return !searchResults.isEmpty();
    }

    public List<String> getProductNames() {
        return productNames.stream()
                .map(WebElement::getText)
                .toList();
    }

    public void openProduct(String productName) {

        WebElement productLink =
                waitUtils.waitForRefreshedElement(driver ->
                        productNames.stream()
                                .filter(element ->
                                        element.getText().trim()
                                                .equalsIgnoreCase(productName))
                                .findFirst()
                                .orElse(null)
                );

        click(productLink);
    }

    public boolean isSearchResultsContainerDisplayed() {
        return isElementDisplayed(searchResultsContainer);
    }

    public String getNoResultsMessage() {
        return getText(noResultsMessage);
    }

    public boolean isNoResultsMessageDisplayed() {
        return isElementDisplayed(noResultsMessage);
    }
}
