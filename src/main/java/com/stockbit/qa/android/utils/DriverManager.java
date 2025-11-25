package com.stockbit.qa.android.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static AndroidDriver driver;

    public static AndroidDriver getDriver() {
        if (driver == null) {
            initializeDriver();
        }
        return driver;
    }

    private static void initializeDriver() {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Android Emulator");

        // If you are testing a specific APK
        options.setApp("/Users/ahmadfahrezi/Downloads/mda-1.0.13-15.apk");

        // Session behavior
        options.setNoReset(true); // keep app state between scenarios within same feature
        options.setFullReset(false); // don't wipe data unless necessary

        try {
            driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723"), // Appium 2.x doesn't use /wd/hub
                    options);

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL", e);
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
