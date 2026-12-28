package com.socialhike.driver;

import com.socialhike.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.net.URL;
import java.time.Duration;

/**
 * Creates the correct AppiumDriver for the configured platform and
 * stores it in {@link DriverManager}. This is the one framework
 * entry point used by both Android and iOS tests.
 */
public final class DriverFactory {

    private static final Logger log = LogManager.getLogger(DriverFactory.class);

    private DriverFactory() {
    }

    public static void initDriver() {
        AppiumDriver driver;
        try {
            URL serverUrl = new URL(ConfigReader.get("appium.server.url"));

            if (ConfigReader.isAndroid()) {
                log.info("Initialising AndroidDriver...");
                driver = new AndroidDriver(serverUrl, buildAndroidOptions());
            } else if (ConfigReader.isIOS()) {
                log.info("Initialising IOSDriver...");
                driver = new IOSDriver(serverUrl, buildIOSOptions());
            } else {
                throw new IllegalArgumentException(
                        "Unsupported platform: " + ConfigReader.getPlatform() + " (use android | ios)");
            }

            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait")));

            DriverManager.setDriver(driver);
            log.info("Driver initialised for platform: {}", ConfigReader.getPlatform());

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialise Appium driver: " + e.getMessage(), e);
        }
    }

    private static UiAutomator2Options buildAndroidOptions() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName(ConfigReader.get("android.automation.name"));
        options.setDeviceName(ConfigReader.get("android.device.name"));
        options.setPlatformVersion(ConfigReader.get("android.platform.version"));
        options.setAppPackage(ConfigReader.get("android.app.package"));
        options.setAppActivity(ConfigReader.get("android.app.activity"));
        options.setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getInt("newCommandTimeout")));
        options.setAutoGrantPermissions(true);

        options.setNoReset(ConfigReader.getBoolean("android.no.reset"));
        if (ConfigReader.getBoolean("android.install.app")) {
            File apk = new File(ConfigReader.get("android.app.path"));
            options.setApp(apk.getAbsolutePath());
        }
        return options;
    }

    private static XCUITestOptions buildIOSOptions() {
        XCUITestOptions options = new XCUITestOptions();
        options.setPlatformName("iOS");
        options.setAutomationName(ConfigReader.get("ios.automation.name"));
        options.setDeviceName(ConfigReader.get("ios.device.name"));
        options.setPlatformVersion(ConfigReader.get("ios.platform.version"));
        options.setBundleId(ConfigReader.get("ios.bundle.id"));
        options.setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getInt("newCommandTimeout")));

        File app = new File(ConfigReader.get("ios.app.path"));
        if (app.exists()) {
            options.setApp(app.getAbsolutePath());
        }
        return options;
    }
}
