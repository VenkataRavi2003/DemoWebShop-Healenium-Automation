
package com.demowebshop.base;

import com.demowebshop.utilities.ConfigReader;
import com.demowebshop.utilities.LoggerUtils;
import com.epam.healenium.SelfHealingDriver;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    private static final Logger logger =
            LoggerUtils.getLogger(DriverFactory.class);

    private WebDriver driver;

    private final ConfigReader configReader = new ConfigReader();

    public WebDriver initializeDriver() {

        String browser = configReader
                .getProperty("browser")
                .toLowerCase();

        logger.info("Initializing browser: {}", browser);

        WebDriver delegate = null;

        try {

            switch (browser) {

                case "chrome":

                    ChromeOptions chromeOptions = new ChromeOptions();
                    delegate = new ChromeDriver(chromeOptions);
                    logger.info("Chrome browser launched successfully");
                    break;

                case "firefox":

                    delegate = new FirefoxDriver();
                    logger.info("Firefox browser launched successfully");
                    break;

                default:

                    throw new IllegalArgumentException(
                            "Unsupported browser: " + browser
                    );
            }

            // Wrap the original WebDriver with Healenium
            driver = SelfHealingDriver.create(delegate);

            logger.info("Healenium SelfHealingDriver initialized successfully");

            driver.manage().window().maximize();
            logger.info("Browser window maximized");

            String baseUrl = configReader.getProperty("baseUrl");
            driver.get(baseUrl);

            logger.info("Navigated to application URL: {}", baseUrl);

            return driver;

        } catch (RuntimeException e) {

            logger.error("Browser initialization failed", e);

            try {
                if (driver != null) {
                    driver.quit();
                } else if (delegate != null) {
                    delegate.quit();
                }
            } catch (RuntimeException cleanupException) {
                logger.error("Error during browser cleanup", cleanupException);
            } finally {
                driver = null;
            }

            throw e;
        }
    }

    public void quitDriver() {

        if (driver != null) {

            logger.info("Closing browser");

            try {
                driver.quit();
                logger.info("Browser closed successfully");

            } catch (RuntimeException e) {
                logger.error("Error while closing browser", e);
                throw e;

            } finally {
                driver = null;
            }

        } else {
            logger.warn("No active browser instance to close");
        }
    }
}
