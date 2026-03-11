package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    private ConfigReader() {}

    public static Properties getProperties() {
        if (prop == null) {
            prop = new Properties();
            try {
                FileInputStream fis = new FileInputStream(
                    System.getProperty("user.dir") + "/src/test/java/resources/Config.properties");
                prop.load(fis);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config.properties: " + e.getMessage());
            }
        }
        return prop;
    }

    public static String get(String key) {
        return getProperties().getProperty(key);
    }
}
