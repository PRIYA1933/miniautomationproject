package org.example.utility;

import java.io.FileInputStream;
import java.util.Properties;

public class Utility {

    private static Properties properties = new Properties();
    public static String fetchPropertyValue(String key) {
        try {
            FileInputStream fis = new FileInputStream(
                    System.getProperty("user.dir") + "/config.properties"
            );
            properties.load(fis);

        } catch (Exception e) {
            throw new RuntimeException(
                    "config.properties file NOT FOUND in project root", e
            );
        }
        return properties.getProperty(key);
    }
}