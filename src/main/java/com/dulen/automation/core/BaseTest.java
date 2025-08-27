package com.dulen.automation.core;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {
    protected WebDriver driver;
    protected final String baseUrl = "https://www.saucedemo.com/";

    @Parameters({"browser","headless"})
    @BeforeMethod(alwaysRun = true)
    @Step("Open browser and navigate to base URL")
    public void setUp(@Optional("chrome") String browser,
                      @Optional("false") String headlessFlag) {
        boolean headless = Boolean.parseBoolean(headlessFlag);
        driver = DriverFactory.create(browser, headless);
        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    @Step("Quit browser")
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    public WebDriver getDriver() {
        return driver;
    }

}

