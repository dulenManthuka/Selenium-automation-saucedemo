package com.dulen.automation.pages;

import com.dulen.automation.utils.Waits;
import org.openqa.selenium.*;

public class CheckoutOverviewPage {
    private final Waits waits;
    private final By finish = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        this.waits = new Waits(driver);
    }
    public void finish() {
        waits.click(finish);
    }
}
