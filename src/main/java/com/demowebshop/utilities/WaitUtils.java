
package com.demowebshop.utilities;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private static final Logger logger =
            LoggerUtils.getLogger(WaitUtils.class);

    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {

        ConfigReader configReader = new ConfigReader();

        int timeout = Integer.parseInt(
                configReader.getProperty("explicitWait")
        );

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(timeout)
        );

        logger.debug("WaitUtils initialized with timeout: {} seconds",
                timeout);
    }

    // Wait using By locator
    public WebElement waitForElementVisible(By locator) {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(locator)
            );
        } catch (TimeoutException e) {
            logger.error("Element visibility timeout for locator: {}",
                    locator, e);
            throw e;
        }
    }

    // Wait using PageFactory WebElement
    public WebElement waitForElementVisible(WebElement element) {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOf(element)
            );
        } catch (TimeoutException e) {
            logger.error("Element visibility timeout", e);
            throw e;
        }
    }

    // Wait until element is clickable using By
    public WebElement waitForElementClickable(By locator) {
        try {
            return wait.until(
                    ExpectedConditions.elementToBeClickable(locator)
            );
        } catch (TimeoutException e) {
            logger.error("Element clickable timeout for locator: {}",
                    locator, e);
            throw e;
        }
    }

    // Wait until element is clickable using WebElement
    public WebElement waitForElementClickable(WebElement element) {
        try {
            return wait.until(
                    ExpectedConditions.elementToBeClickable(element)
            );
        } catch (TimeoutException e) {
            logger.error("Element clickable timeout", e);
            throw e;
        }
    }

    // Wait for an element condition and refresh stale references
    public WebElement waitForRefreshedElement(
            ExpectedCondition<WebElement> condition) {

        try {
            return wait.until(
                    ExpectedConditions.refreshed(condition)
            );
        } catch (TimeoutException e) {
            logger.error("Refreshed element wait timed out", e);
            throw e;
        }
    }

    // Wait until element is present in DOM
    public WebElement waitForElementPresent(By locator) {
        try {
            return wait.until(
                    ExpectedConditions.presenceOfElementLocated(locator)
            );
        } catch (TimeoutException e) {
            logger.error("Element presence timeout for locator: {}",
                    locator, e);
            throw e;
        }
    }

    // Wait until browser alert is present
    public Alert waitForAlert() {
        try {
            return wait.until(
                    ExpectedConditions.alertIsPresent()
            );
        } catch (TimeoutException e) {
            logger.error("Browser alert wait timed out", e);
            throw e;
        }
    }
}
