package com.socialhike.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * "Your people. Your possibilities." auth-choice screen.
 */
public class WelcomePage extends BasePage {

    private static final By CREATE_ACCOUNT = AppiumBy.accessibilityId("Create an account");
    private static final By HAVE_ACCOUNT    = AppiumBy.accessibilityId("I already have an account");

    public boolean isDisplayed() {
        return isDisplayed(HAVE_ACCOUNT);
    }

    public LoginPage goToSignIn() {
        tap(HAVE_ACCOUNT);
        return new LoginPage();
    }

    public void goToCreateAccount() {
        tap(CREATE_ACCOUNT);
    }
}
