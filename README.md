# SocialHike – Mobile Automation Framework

Appium + Java automation framework for the **SocialHike** app (Android & iOS),
built from scratch to industry standards.

## Tech stack

| Concern            | Tool                                   |
|--------------------|----------------------------------------|
| Language           | Java 17                                |
| Build              | Maven                                  |
| Mobile driver      | Appium (java-client 9.x)               |
| Test runner        | TestNG                                 |
| BDD                | Cucumber 7 (Gherkin `.feature` files)  |
| Design pattern     | Page Object Model (POM)                |
| Data-Driven (DDT)  | Excel (Apache POI) + JSON (Jackson)    |
| Reporting          | Allure + Cucumber HTML                 |
| Logging            | Log4j2                                 |
| CI                 | Jenkins (`Jenkinsfile`)                |

## Project structure

```
SocialHike-Automation/
├── pom.xml                     # Maven deps + build
├── testng.xml                  # TestNG suite
├── Jenkinsfile                 # CI pipeline
├── app/                        # put the .apk / .ipa here (git-ignored)
└── src/
    ├── main/java/com/socialhike/
    │   ├── config/   ConfigReader
    │   ├── driver/   DriverFactory + DriverManager (ThreadLocal)
    │   ├── pages/    BasePage + page objects (POM)
    │   └── utils/    ExcelReader, JsonReader, ScreenshotUtils (DDT + helpers)
    └── test/
        ├── java/com/socialhike/
        │   ├── hooks/           Cucumber @Before/@After
        │   ├── stepdefinitions/ Gherkin step glue
        │   └── runners/         TestRunner (Cucumber + TestNG)
        └── resources/
            ├── config/config.properties
            ├── features/*.feature
            ├── testdata/*.json / *.xlsx
            ├── log4j2.xml
            └── allure.properties
```

> **Note on the project path:** this project lives under a folder with non-ASCII
> characters (`…\文件\…`). A `.mvn/jvm.config` forces Maven to UTF-8 so the build
> works despite the Windows code page — do not delete it. If you ever move the
> project, an ASCII path (e.g. `C:\work\SocialHike-Automation`) avoids the issue
> entirely.

## Prerequisites

- JDK 17 (`JAVA_HOME` set)
- Maven (`mvn -v` works)
- Node.js + Appium 2.x  (`npm i -g appium`)
- Appium driver: `appium driver install uiautomator2`
- Android SDK / emulator (or a real device with USB debugging)
- (iOS, later) a Mac with Xcode + `appium driver install xcuitest`

## Configure the app

1. Drop the build into `app/` (e.g. `app/SocialHike.apk`).
2. Set the real values in `src/test/resources/config/config.properties`:
   - `android.app.package`, `android.app.activity`
   - `android.device.name`, `android.platform.version`
3. Replace the placeholder locators in `pages/LoginPage.java` using Appium Inspector.

### Get package & activity from an installed app

```bash
# with the app open on the emulator
adb shell dumpsys window | findstr mCurrentFocus      # Windows (PowerShell/cmd)
# or from the apk:
aapt dump badging app/SocialHike.apk | findstr "package launchable-activity"
```

## Run

```bash
# 1. Start the emulator and Appium server (appium)
# 2. Run smoke tests on Android
mvn clean test -Dplatform=android -Dcucumber.filter.tags="@smoke"

# Regression
mvn clean test -Dplatform=android -Dcucumber.filter.tags="@regression"

# iOS (on a Mac later)
mvn clean test -Dplatform=ios -Dcucumber.filter.tags="@smoke"
```

## Reports

```bash
# Allure (needs the Allure CLI: https://allurereport.org)
allure serve target/allure-results
```

Cucumber HTML report: `target/cucumber-report/cucumber.html`
Logs: `target/logs/automation.log`
```
