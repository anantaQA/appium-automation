package com.socialhike.pages;

import com.socialhike.config.ConfigReader;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import java.time.Duration;

/**
 * Logged-in home dashboard. The bottom navigation tabs (Home / Explore / You)
 * are stable accessibility ids and make a reliable "am I logged in?" check,
 * unlike the time/username-dependent greeting.
 */
public class HomePage extends BasePage {

    private static final By NAV_HOME    = AppiumBy.accessibilityId("Home");
    private static final By NAV_EXPLORE = AppiumBy.accessibilityId("Explore");
    private static final By NAV_YOU      = AppiumBy.accessibilityId("You");

    // Post-login NATIVE Android notification-permission dialog
    // (com.android.permissioncontroller) — located by its stable OS resource-ids.
    private static final By ALLOW_NOTIF =
            AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button");
    private static final By DENY_NOTIF =
            AppiumBy.id("com.android.permissioncontroller:id/permission_deny_button");

    public boolean isLoggedIn() {
        // The post-login notification dialog appears a moment AFTER login, so we
        // poll: keep dismissing it until the home dashboard (bottom nav) is up.
        long endAt = System.currentTimeMillis()
                + Duration.ofSeconds(ConfigReader.getInt("explicit.wait")).toMillis();
        while (System.currentTimeMillis() < endAt) {
            dismissNotificationPromptIfPresent();
            if (isPresentNow(NAV_EXPLORE) && isPresentNow(NAV_YOU)) {
                return true;
            }
            sleep(500);
        }
        return isPresentNow(NAV_EXPLORE) && isPresentNow(NAV_YOU);
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void dismissNotificationPromptIfPresent() {
        if (isPresentNow(DENY_NOTIF)) {
            log.info("Dismissing notification prompt");
            tap(DENY_NOTIF);
        } else if (isPresentNow(ALLOW_NOTIF)) {
            tap(ALLOW_NOTIF);
        }
    }

    public void tapHome() {
        tap(NAV_HOME);
    }

    public void tapExplore() {
        tap(NAV_EXPLORE);
    }

    public void tapYou() {
        tap(NAV_YOU);
    }
}
