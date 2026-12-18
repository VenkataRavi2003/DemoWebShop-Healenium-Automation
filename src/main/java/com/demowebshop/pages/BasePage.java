
package com.demowebshop.pages;

import com.demowebshop.utilities.LoggerUtils;
import com.demowebshop.utilities.WaitUtils;

import org.apache.logging.log4j.Logger;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    protected WebDriver driver;
    protected WaitUtils waitUtils;

    protected final Logger logger =
            LoggerUtils.getLogger(getClass());

    // Tracks the element involved in the latest failed operation
    private static final ThreadLocal<WebElement> failedElement =
            new ThreadLocal<>();

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Store failed element
    private void trackFailedElement(WebElement element) {
        failedElement.set(element);
    }

    // Allow child page classes to register an element for failure highlighting
    protected void trackElementForFailure(WebElement element) {
        trackFailedElement(element);
    }

    // Get tracked failed element
    public static WebElement getFailedElement() {
        return failedElement.get();
    }

    // Clear tracked failed element
    public static void clearFailedElement() {
        failedElement.remove();
    }

    // Navigate to URL
    public void navigateTo(String url) {
        logger.info("Navigating to URL: {}", url);
        driver.get(url);
        logger.info("Successfully navigated to URL: {}", url);
    }

    // Click PageFactory WebElement
    protected void click(WebElement element) {
        try {
            waitUtils.waitForElementClickable(element).click();
            logger.info("Element clicked successfully");

        } catch (RuntimeException e) {
            trackFailedElement(element);
            logger.error("Click operation failed", e);
            throw e;
        }
    }

    // Enter text into PageFactory WebElement
    protected void enterText(WebElement element, String text) {
        try {
            WebElement visibleElement =
                    waitUtils.waitForElementVisible(element);

            visibleElement.clear();
            visibleElement.sendKeys(text);

            // Do not log entered text because it may contain credentials.
            logger.info("Text entered successfully into an element");

        } catch (RuntimeException e) {
            trackFailedElement(element);
            logger.error("Text entry operation failed", e);
            throw e;
        }
    }

    // Get text from PageFactory WebElement
    protected String getText(WebElement element) {
        try {
            String value =
                    waitUtils.waitForElementVisible(element).getText();

            logger.debug("Retrieved text from an element");
            return value;

        } catch (RuntimeException e) {
            trackFailedElement(element);
            logger.error("Get text operation failed", e);
            throw e;
        }
    }


    protected boolean isElementDisplayed(WebElement element) {
        try {
            boolean displayed =
                    waitUtils.waitForElementVisible(element).isDisplayed();

            if (!displayed) {
                trackFailedElement(element);
            }

            logger.debug("Element visibility checked: {}", displayed);
            return displayed;

        } catch (TimeoutException e) {
            trackFailedElement(element);
            logger.debug("Element was not visible within the wait timeout");
            return false;
        }
    }


    // Highlight failed element with red border
    public void highlightFailedElement() {
        WebElement element = getFailedElement();

        if (element == null) {
            logger.info("No failed element available for highlighting");
            return;
        }

        try {
            if (element.isDisplayed()) {
                JavascriptExecutor js =
                        (JavascriptExecutor) driver;

                js.executeScript(
                        "arguments[0].scrollIntoView({block:'center'});"
                                + "arguments[0].style.setProperty("
                                + "'border','4px solid red','important');"
                                + "arguments[0].style.setProperty("
                                + "'box-shadow','0 0 8px red','important');",
                        element
                );

                logger.info("Failed element highlighted with red border");
            }

        } catch (RuntimeException e) {
            logger.warn("Unable to highlight failed element", e);
        }
    }

    // Get page title
    public String getPageTitle() {
        String title = driver.getTitle();
        logger.debug("Current page title: {}", title);
        return title;
    }

    // Get current URL
    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        logger.debug("Current URL: {}", url);
        return url;
    }
}
