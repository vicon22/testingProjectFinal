package com.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    private static Properties properties;

    static {
        properties = new Properties();
        try {
            FileInputStream fileInputStream = new FileInputStream(
                    "src/test/resources/config.properties"
            );
            properties.load(fileInputStream);
        } catch (IOException e) {
            // Если файл не найден, используем значения по умолчанию
            properties.setProperty("habr.url", "https://habr.com");
            properties.setProperty("browser", "chrome");
            properties.setProperty("appium.server.url", "http://localhost:4723");
            properties.setProperty("appium.app.package", "org.wikipedia");
            properties.setProperty("appium.app.activity", ".main.MainActivity");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getHabrUrl() {
        return getProperty("habr.url");
    }

    public static String getAppiumServerUrl() {
        return getProperty("appium.server.url");
    }

    public static String getAppPackage() {
        return getProperty("appium.app.package");
    }

    public static String getAppActivity() {
        return getProperty("appium.app.activity");
    }
}

