package utils;  

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesReader {

    private static Properties properties;

    // Static block loads the properties file once when class is loaded
    static {
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file");
        }
    }

    // Public method to get property by key
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if(value != null) {
            return value;
        } else {
            throw new RuntimeException("Property " + key + " not found in config.properties");
        }
    }
}