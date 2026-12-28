package com.socialhike.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * 3-page intro carousel shown on a fresh launch.
 * We just need to Skip it to reach the Welcome screen.
 */
public class OnboardingPage extends BasePage {

    private static final By SKIP = AppiumBy.accessibilityId("Skip");
    private static final By NEXT = AppiumBy.accessibilityId("Next");

    public boolean isDisplayed() {
        // Full wait: onboarding is deterministic on a clean start and the wait
        // returns the moment the Skip button appears (handles cold-start splash).
        return isDisplayed(SKIP);
    }

    /** Skips onboarding only if it is actually on screen (defensive for noReset=true). */
    public void skipIfPresent() {
        if (isDisplayed()) {
            log.info("Onboarding present - skipping");
            tap(SKIP);
        } else {
            log.info("Onboarding not present - continuing");
        }
    }

    public void tapNext() {
        tap(NEXT);
    }
}
