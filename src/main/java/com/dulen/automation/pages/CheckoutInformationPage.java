package com.dulen.automation.pages;

import com.dulen.automation.utils.Waits;
import org.openqa.selenium.*;

public class CheckoutInformationPage {
    private final Waits waits;
    private final By first = By.id("first-name");
    private final By last = By.id("last-name");
    private final By zip = By.id("postal-code");
    private final By cont = By.id("continue");

    public CheckoutInformationPage(WebDriver driver) {
        this.waits = new Waits(driver);
    }
    public void fillAndContinue(String f, String l, String z) {
        waits.type(first, f);
        waits.type(last, l);
        waits.type(zip, z);
        waits.click(cont);
    }
}

