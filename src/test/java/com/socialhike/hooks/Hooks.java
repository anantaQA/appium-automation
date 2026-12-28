package com.socialhike.hooks;

import com.socialhike.driver.DriverFactory;
import com.socialhike.driver.DriverManager;
import com.socialhike.utils.AppUtils;
import com.socialhike.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Cucumber lifecycle hooks: start a fresh driver before each scenario,
 * attach a screenshot on failure, and always quit the driver afterwards.
 */
public class Hooks {

    private static final Logger log = LogManager.getLogger(Hooks.class);

    @Before(order = 0)
    public void setUp(Scenario scenario) {
        log.info("===== START SCENARIO: {} =====", scenario.getName());
        DriverFactory.initDriver();
        // Guarantee a clean, logged-out start for every scenario.
        AppUtils.restartClean();
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            log.error("Scenario FAILED: {}", scenario.getName());
            ScreenshotUtils.attachToAllure("Failure - " + scenario.getName());
        }
        DriverManager.quitDriver();
        log.info("===== END SCENARIO: {} =====", scenario.getName());
    }
}
