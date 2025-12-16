package com.example.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class WebDriverFactory {

    public static WebDriver create(String browser, String remoteUrl) {
        if (remoteUrl != null && !remoteUrl.isEmpty()) {
            try {
                MutableCapabilities caps;
                if (browser.equalsIgnoreCase("firefox")) caps = new FirefoxOptions();
                else if (browser.equalsIgnoreCase("edge")) caps = new EdgeOptions();
                else caps = new ChromeOptions();
                return new RemoteWebDriver(new URL(remoteUrl), caps);
            } catch (Exception e) {
                throw new RuntimeException("Remote driver creation failed: " + e.getMessage(), e);
            }
        }

        switch (browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions fo = new FirefoxOptions();
                WebDriver fd = new FirefoxDriver(fo);
                fd.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                return fd;
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions eo = new EdgeOptions();
                WebDriver ed = new EdgeDriver(eo);
                ed.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                return ed;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions co = new ChromeOptions();
                WebDriver cd = new ChromeDriver(co);
                cd.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                return cd;
        }
    }
}
