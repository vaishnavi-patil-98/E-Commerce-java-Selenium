package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    private WebDriver driver;
    private By placeOrderBtn = By.cssSelector("button.place-order, button[type='submit']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void placeOrder() {
        try {
            driver.findElement(placeOrderBtn).click();
        } catch (Exception ignored) {}
    }
}
