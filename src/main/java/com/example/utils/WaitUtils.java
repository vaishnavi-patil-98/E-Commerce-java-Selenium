package com.example.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    public static WebElement waitForElementVisible(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, 
            Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("timeout"))));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static void waitForElementClickable(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, 
            Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("timeout"))));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}
