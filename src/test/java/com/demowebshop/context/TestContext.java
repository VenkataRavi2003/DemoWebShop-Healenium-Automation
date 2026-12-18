
package com.demowebshop.context;

import com.demowebshop.base.DriverFactory;
import com.demowebshop.utilities.LoggerUtils;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

public class TestContext {

    private static final Logger logger =
            LoggerUtils.getLogger(TestContext.class);

    private final DriverFactory driverFactory;
    private WebDriver driver;

    public TestContext() {

        driverFactory = new DriverFactory();

        logger.debug("TestContext initialized");
    }

    public WebDriver initializeDriver() {

        logger.info("Initializing WebDriver through TestContext");

        try {
            driver = driverFactory.initializeDriver();

            logger.info("WebDriver initialized successfully");

            return driver;

        } catch (RuntimeException e) {

            logger.error("WebDriver initialization failed in TestContext", e);

            throw e;
        }
    }

    public WebDriver getDriver() {

        if (driver == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialized. Initialize the browser first."
            );
        }

        return driver;
    }

    public void quitDriver() {

        logger.info("Closing WebDriver through TestContext");

        try {
            driverFactory.quitDriver();

            logger.info("WebDriver closed successfully");

        } catch (RuntimeException e) {

            logger.error("Failed to close WebDriver in TestContext", e);

            throw e;

        } finally {
            driver = null;
        }
    }
}
