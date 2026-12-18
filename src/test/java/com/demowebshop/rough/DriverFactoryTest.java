
package com.demowebshop.rough;

import com.demowebshop.base.DriverFactory;
import com.demowebshop.utilities.ConfigReader;
import org.openqa.selenium.WebDriver;

public class DriverFactoryTest {

    public static void main(String[] args) throws Throwable{

        DriverFactory driverFactory = new DriverFactory();

        try {

            WebDriver driver = driverFactory.initializeDriver();

            ConfigReader configReader = new ConfigReader();

            String url = configReader.getProperty("baseUrl");

            driver.get(url);

            Thread.sleep(2000); // Wait for 2 seconds to observe the browser
            System.out.println("Browser launched successfully!");

            System.out.println("Page Title: " + driver.getTitle());

        } finally {

            driverFactory.quitDriver();

            System.out.println("Browser closed successfully!");
        }
    }
}
