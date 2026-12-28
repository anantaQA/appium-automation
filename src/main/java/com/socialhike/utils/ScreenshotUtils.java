package com.socialhike.utils;

import com.socialhike.driver.DriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;

/**
 * Captures screenshots and attaches them to the Allure report.
 */
public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    public static byte[] capture() {
        return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
    }

    /** Attaches a PNG to the current Allure step/scenario. */
    public static void attachToAllure(String name) {
        try {
            Allure.addAttachment(name, new ByteArrayInputStream(capture()));
        } catch (Exception ignored) {
            // never let a screenshot failure mask the real test failure
        }
    }
}
