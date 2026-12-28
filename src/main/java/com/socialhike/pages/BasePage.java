package com.socialhike.pages;

import com.socialhike.config.ConfigReader;
import com.socialhike.driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Parent of every page object. Holds the driver + an explicit wait and
 * common reusable actions so page classes stay thin and readable.
 */
public abstract class BasePage {

    protected final AppiumDriver driver;
    protected final WebDriverWait wait;
    protected final WebDriverWait shortWait;
    protected final Logger log = LogManager.getLogger(getClass());

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait")));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("short.wait")));
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void tap(By locator) {
        log.info("Tapping element: {}", locator);
        waitForClickable(locator).click();
    }

    protected void type(By locator, String text) {
        log.info("Typing '{}' into: {}", text, locator);
        WebElement el = waitForVisible(locator);
        el.click();          // focus the field first (needed for React-Native inputs)
        el.clear();
        el.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    /** Waits up to explicit.wait for the element; false if never visible. */
    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Instant presence check (no long wait) — for optional elements. */
    protected boolean isPresentNow(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    /** Waits only short.wait seconds — for optional elements that may not appear. */
    protected boolean isDisplayedShort(By locator) {
        try {
            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }
}
