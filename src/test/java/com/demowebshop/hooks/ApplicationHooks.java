
package com.demowebshop.hooks;

import com.demowebshop.context.TestContext;
import com.demowebshop.pages.BasePage;
import com.demowebshop.utilities.LoggerUtils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ApplicationHooks {

    private static final Logger logger =
            LoggerUtils.getLogger(ApplicationHooks.class);

    private final TestContext testContext;

    // Constructor injection
    public ApplicationHooks(TestContext testContext) {
        this.testContext = testContext;
    }

    // Execute before each scenario
    @Before
    public void setUp(Scenario scenario) {

        // Clear previous scenario's failed element
        BasePage.clearFailedElement();

        logger.info("========== Scenario Started: {} ==========",
                scenario.getName());

        try {
            testContext.initializeDriver();
            logger.info("Browser setup completed successfully");

        } catch (RuntimeException e) {
            logger.error("Browser setup failed for scenario: {}",
                    scenario.getName(), e);
            throw e;
        }
    }

    // Execute after each scenario
    @After
    public void tearDown(Scenario scenario) {

        logger.info("Scenario '{}' execution status: {}",
                scenario.getName(), scenario.getStatus());

        try {
            if (scenario.isFailed()) {

                WebDriver driver = testContext.getDriver();

                if (driver != null) {

                    // Highlight failed element before screenshot
                    BasePage basePage = new BasePage(driver);
                    basePage.highlightFailedElement();

                    // Capture screenshot
                    byte[] screenshot =
                            ((TakesScreenshot) driver)
                                    .getScreenshotAs(OutputType.BYTES);

                    // Attach screenshot to Cucumber and Allure
                    scenario.attach(
                            screenshot,
                            "image/png",
                            "Failure Screenshot"
                    );

                    logger.info(
                            "Failure screenshot captured and attached for scenario: {}",
                            scenario.getName()
                    );

                } else {
                    logger.warn(
                            "Screenshot not captured because WebDriver is null"
                    );
                }
            }

        } catch (Exception e) {
            logger.error(
                    "Failed to highlight element or attach screenshot", e
            );

        } finally {

            // Clear tracked element after scenario
            BasePage.clearFailedElement();

            try {
                testContext.quitDriver();
                logger.info("Browser teardown completed successfully");

            } catch (RuntimeException e) {
                logger.error("Browser teardown failed for scenario: {}",
                        scenario.getName(), e);
                throw e;

            } finally {
                logger.info(
                        "========== Scenario Finished: {} ==========",
                        scenario.getName()
                );
            }
        }
    }
}
