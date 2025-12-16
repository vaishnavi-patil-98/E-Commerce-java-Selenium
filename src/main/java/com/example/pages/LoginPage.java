package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By signInButton = By.id("signin");          // the first button you must click
    private By usernameInput = By.cssSelector("input#username.form-control"); 
    private By passwordInput = By.cssSelector("input#password.form-control");
    private By loginBtn = By.id("login-btn");           // login form submit

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String username, String password) {
        driver.findElement(signInButton).click();        // open login popup

        driver.findElement(usernameInput).sendKeys(username);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginBtn).click();
    }
}
