package com.demowebshop.utilities;
import org.apache.logging.log4j.Logger;
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Logger logger =
            LoggerUtils.getLogger(ConfigReader.class);

    private final Properties properties = new Properties();

    public ConfigReader() {

        String configFile = "config/config.properties";

        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream(configFile)) {

            if (input == null) {
                throw new IllegalStateException(
                        "Unable to find configuration file: " + configFile
                );
            }

            properties.load(input);

            logger.info("Configuration file loaded successfully");

        } catch (IOException e) {

            logger.error("Failed to load configuration file: {}",
                    configFile, e);

            throw new RuntimeException(
                    "Failed to load configuration file", e
            );
        }
    }

    public String getProperty(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {

            logger.error("Missing or empty configuration property: {}", key);

            throw new IllegalArgumentException(
                    "Property not found or empty: " + key
            );
        }

        return value.trim();
    }
}
