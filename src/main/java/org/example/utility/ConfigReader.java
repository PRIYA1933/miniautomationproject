package org.example.utility;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    static {
        try {
            properties = new Properties();
            // Try to load from classpath first (works for both IDE and Maven)
            InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");

            if (input == null) {
                // Fallback to file path
                input = new FileInputStream("config.properties");
            }
            properties.load(input);
            if (input != null) {
                input.close();
            }
        } catch (IOException e) {
            System.out.println("Error loading properties file: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public static String getProperty(String key) {
        if (properties == null) {
            System.out.println("Properties file not loaded!");
            return null;
        }
        return properties.getProperty(key);
    }
}

