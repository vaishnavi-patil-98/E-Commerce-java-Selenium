package com.example.base;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.example.utils.ExtentManager;
import com.example.utils.WebDriverFactory;
import com.example.utils.ConfigReader;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest testLogger;

    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getExtent();
    }

    @BeforeMethod
    @Parameters({"browser", "remoteUrl"})
    public void setUp(@Optional("chrome") String browser,
                      @Optional("") String remoteUrl) {

        driver = WebDriverFactory.create(browser, remoteUrl);
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("baseUrl"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
