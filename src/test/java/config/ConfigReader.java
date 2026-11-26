package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    public static void loadProperties(String fileName) {
        if (properties != null) {
            return; // Already loaded
        }
        Properties loadedProperties = new Properties();
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {
            if (input == null) {
                throw new RuntimeException("Properties file not found: " + fileName);
            }
            loadedProperties.load(input);
            System.out.println("Configuration loaded.");
            properties = loadedProperties;
        } catch (IOException e) {
            throw new RuntimeException("Unable to load properties file: " + fileName, e);
        }
    }

    public static String getProperty(String key) {
        if (properties == null) {
            throw new IllegalStateException(
                    "Configuration has not been loaded.");
        }
        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Missing configuration property: " + key);
        }
        return value;
    }
}
