package ru.netology.appium;

import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmptyInputTest extends BaseTest {

    @Test
    void shouldNotChangeTextWhenInputIsEmptyOrSpaces() {
        By textToBeChanged = AppiumBy.id(APP_PACKAGE + ":id/textToBeChanged");
        By userInput = AppiumBy.id(APP_PACKAGE + ":id/userInput");
        By buttonChange = AppiumBy.id(APP_PACKAGE + ":id/buttonChange");

        String before = waitVisible(textToBeChanged).getText();

        WebElement input = waitVisible(userInput);

        // пусто
        input.clear();
        driver.findElement(buttonChange).click();
        assertEquals(before, waitVisible(textToBeChanged).getText());

        // пробелы
        input.clear();
        input.sendKeys("   ");
        driver.findElement(buttonChange).click();
        assertEquals(before, waitVisible(textToBeChanged).getText());
    }
}