package com.socialhike.pages;

import com.socialhike.config.ConfigReader;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Social Hike "Welcome back / Hello" login form.
 *
 * Locators were captured live from the running app (v1.0.0):
 *  - The app exposes NO resource-ids (React-Native style), so buttons/labels
 *    are located by accessibility id (content-desc) and the input fields,
 *    which carry neither id nor content-desc, by EditText instance.
 *  - iOS accessibility ids usually match the Android content-desc labels;
 *    adjust the IOS_* constants once you run on a Mac.
 */
public class LoginPage extends BasePage {

    // ---- Android ----
    private static final By ANDROID_EMAIL =
            AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(0)");
    private static final By ANDROID_PASSWORD =
            AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(1)");
    private static final By ANDROID_SIGN_IN = AppiumBy.accessibilityId("Sign in");
    private static final By ANDROID_FORGOT = AppiumBy.accessibilityId("Forgot password?");

    // ---- iOS (verify on a Mac; labels likely identical) ----
    private static final By IOS_EMAIL = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeTextField'");
    private static final By IOS_PASSWORD = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeSecureTextField'");
    private static final By IOS_SIGN_IN = AppiumBy.accessibilityId("Sign in");
    private static final By IOS_FORGOT = AppiumBy.accessibilityId("Forgot password?");

    private By email()   { return ConfigReader.isAndroid() ? ANDROID_EMAIL : IOS_EMAIL; }
    private By password(){ return ConfigReader.isAndroid() ? ANDROID_PASSWORD : IOS_PASSWORD; }
    private By signIn()  { return ConfigReader.isAndroid() ? ANDROID_SIGN_IN : IOS_SIGN_IN; }
    private By forgot()  { return ConfigReader.isAndroid() ? ANDROID_FORGOT : IOS_FORGOT; }

    public boolean isDisplayed() {
        return isDisplayed(signIn());
    }

    public LoginPage enterEmail(String value) {
        type(email(), value);
        return this;
    }

    public LoginPage enterPassword(String value) {
        type(password(), value);
        return this;
    }

    public void tapSignIn() {
        tap(signIn());
    }

    public void login(String email, String pwd) {
        enterEmail(email).enterPassword(pwd).tapSignIn();
    }

    public void tapForgotPassword() {
        tap(forgot());
    }
}
