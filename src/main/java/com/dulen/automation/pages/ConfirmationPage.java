package com.dulen.automation.pages;

import com.dulen.automation.utils.Waits;
import org.openqa.selenium.*;

public class ConfirmationPage {
    private final Waits waits;
    private final By completeHeader = By.cssSelector(".complete-header");

    public ConfirmationPage(WebDriver driver) {
        this.waits = new Waits(driver);
    }
    public String successMessage() {
        return waits.visible(completeHeader).getText();
    }
}
