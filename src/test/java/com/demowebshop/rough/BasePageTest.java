
package com.demowebshop.rough;

import com.demowebshop.base.DriverFactory;
import com.demowebshop.pages.HomePage;
import com.demowebshop.utilities.ConfigReader;
import org.openqa.selenium.WebDriver;

public class BasePageTest {

    public static void main(String[] args) {

        DriverFactory driverFactory = new DriverFactory();

        try {

            // Initialize browser
            WebDriver driver = driverFactory.initializeDriver();

            // Read application URL
            ConfigReader configReader = new ConfigReader();
            String url = configReader.getProperty("baseUrl");

            // Create HomePage object
            HomePage homePage = new HomePage(driver);

            // Navigate to application
            homePage.navigateTo(url);

            // Verify page title
            String title = homePage.getPageTitle();
            System.out.println("Page Title: " + title);

            // Verify current URL
            String currentUrl = homePage.getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);

            // Verify homepage logo
            boolean isLogoDisplayed = homePage.isLogoDisplayed();
            System.out.println("Logo Displayed: " + isLogoDisplayed);

        } finally {

            // Close browser
            driverFactory.quitDriver();

            System.out.println("Browser closed successfully!");
        }
    }
}
