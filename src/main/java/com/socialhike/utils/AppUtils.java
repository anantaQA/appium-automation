package com.socialhike.utils;

import com.socialhike.config.ConfigReader;
import com.socialhike.driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

/**
 * App lifecycle helpers. Clearing app data before a scenario guarantees a
 * deterministic logged-out start (onboarding), independent of what a previous
 * test left behind — more reliable than noReset for an externally-installed app.
 */
public final class AppUtils {

    private static final Logger log = LogManager.getLogger(AppUtils.class);

    private AppUtils() {
    }

    /** Clears the app's data and relaunches it from the launcher activity. */
    public static void restartClean() {
        if (!ConfigReader.isAndroid()) {
            return; // iOS: use fullReset capability instead
        }
        AppiumDriver driver = DriverManager.getDriver();
        String appId = ConfigReader.get("android.app.package");
        log.info("Clearing app data and relaunching: {}", appId);
        driver.executeScript("mobile: clearApp", Map.of("appId", appId));
        ((InteractsWithApps) driver).activateApp(appId);
    }
}
