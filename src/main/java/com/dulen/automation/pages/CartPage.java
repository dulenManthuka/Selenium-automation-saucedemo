package com.dulen.automation.pages;

import com.dulen.automation.utils.Waits;
import org.openqa.selenium.*;

public class CartPage {
    private final Waits waits;
    private final By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.waits = new Waits(driver);
    }
    public void checkout() {
        waits.click(checkoutBtn);
    }
}

