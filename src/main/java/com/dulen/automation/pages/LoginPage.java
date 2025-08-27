package com.dulen.automation.pages;

import com.dulen.automation.utils.Waits;
import org.openqa.selenium.*;

public class LoginPage {
    private final WebDriver driver;
    private final Waits waits;

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By error = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
    }

    public void login(String user, String pass) {
        waits.type(username, user);
        waits.type(password, pass);
        waits.click(loginBtn);
    }

    public String getError() {
        try {
            return driver.findElement(error).getText();
        } catch (NoSuchElementException e) {
            return null;
        }
    }
}
