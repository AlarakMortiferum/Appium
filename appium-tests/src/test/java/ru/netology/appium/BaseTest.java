package ru.netology.appium;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.net.URI;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public abstract class BaseTest {

    protected static final String APP_PACKAGE = "ru.netology.testing.uiautomator";

    protected static final String APP_PATH = System.getProperty(
            "appPath",
            defaultApkPath()
    );

    protected static final String APPIUM_URL = System.getProperty(
            "appiumUrl",
            "http://127.0.0.1:4723"
    );

    protected static final String UDID = System.getProperty(
            "udid",
            "emulator-5554"
    );

    protected AndroidDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setUdid(UDID)
                .setApp(APP_PATH)
                .setAppPackage(APP_PACKAGE)
                .setAppActivity(APP_PACKAGE + ".MainActivity");

        options.setCapability("appium:ignoreHiddenApiPolicyError", true);

        URL url = URI.create(APPIUM_URL).toURL();
        driver = new AndroidDriver(url, options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        waitVisible(AppiumBy.id(APP_PACKAGE + ":id/userInput"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private static String defaultApkPath() {
        Path p = Paths.get("..", "sample", "app", "build", "outputs", "apk", "debug", "app-debug.apk");
        return p.toAbsolutePath().normalize().toString();
    }
}