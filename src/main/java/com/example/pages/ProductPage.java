package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage {

    private WebDriver driver;

    private By products = By.cssSelector(".shelf-item");
    private By addToCartButtons = By.cssSelector(".shelf-item__buy-btn");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getProductsCount() {
        return driver.findElements(products).size();
    }

    public void addFirstProductToCart() {

        // WAIT UNTIL ADD TO CART BUTTONS ARE CLICKABLE
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButtons));

        // CLICK FIRST ADD TO CART BUTTON
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        buttons.get(0).click();
    }
}
