package com.socialhike.driver;

import io.appium.java_client.AppiumDriver;

/**
 * Thread-safe holder for the active AppiumDriver.
 * Using ThreadLocal lets TestNG/Cucumber run scenarios in parallel safely.
 */
public final class DriverManager {

    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static AppiumDriver getDriver() {
        AppiumDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException(
                    "Driver is not initialised for this thread. Did DriverFactory.initDriver() run in @Before hook?");
        }
        return driver;
    }

    public static void setDriver(AppiumDriver driver) {
        DRIVER.set(driver);
    }

    public static void quitDriver() {
        AppiumDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
