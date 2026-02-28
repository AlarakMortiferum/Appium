package ru.netology.appium;

import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OpenNewActivityTest extends BaseTest {

    @Test
    void shouldOpenNewActivityAndShowSameText() {
        String expected = "Netology UIA";

        By userInput = AppiumBy.id(APP_PACKAGE + ":id/userInput");
        By buttonActivity = AppiumBy.id(APP_PACKAGE + ":id/buttonActivity");

        By textOnSecondScreen = AppiumBy.id(APP_PACKAGE + ":id/text");

        waitVisible(userInput).clear();
        driver.findElement(userInput).sendKeys(expected);
        driver.findElement(buttonActivity).click();

        String actual = waitVisible(textOnSecondScreen).getText();
        assertEquals(expected, actual);
    }
}