package com.automation.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public class AppiumDriverManager {
    private static AndroidDriver driver;

    public static AndroidDriver getDriver() {
        if (driver == null) {
            try {
                UiAutomator2Options options = new UiAutomator2Options();
                
                // Настройки для Wikipedia приложения
                options.setPlatformName("Android");
                options.setDeviceName("Android Emulator");
                options.setAppPackage(Config.getAppPackage());
                options.setAppActivity(Config.getAppActivity());
                options.setAutomationName("UiAutomator2");
                
                // Если нужно использовать APK файл вместо установленного приложения
                // options.setApp("/path/to/wikipedia.apk");
                
                // Настройки таймаутов
                options.setNewCommandTimeout(Duration.ofSeconds(60));
                
                URI appiumServerUri = URI.create(Config.getAppiumServerUrl());
                driver = new AndroidDriver(appiumServerUri.toURL(), options);
                
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            } catch (MalformedURLException e) {
                throw new RuntimeException("Неверный URL Appium сервера", e);
            }
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public static AndroidDriver getCurrentDriver() {
        return driver;
    }
}

