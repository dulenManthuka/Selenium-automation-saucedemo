package com.dulen.automation.tests;

import com.dulen.automation.core.BaseTest;
import com.dulen.automation.pages.*;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("SauceDemo")
@Feature("Cart & Checkout")
public class CartAndCheckoutTests extends BaseTest {

    @Test(description="Add two items and complete checkout")
    @Story("E2E purchase flow")
    public void addItemsAndCheckout() {
        // login
        new LoginPage(driver).login("standard_user", "secret_sauce");

        // add items
        InventoryPage inv = new InventoryPage(driver);
        inv.addFirstNItems(2);
        Assert.assertEquals(inv.cartCount(), 2, "Cart badge should show 2");
        inv.goToCart();

        // checkout steps
        new CartPage(driver).checkout();
        new CheckoutInformationPage(driver).fillAndContinue("Dilshan", "Perera", "10001");
        new CheckoutOverviewPage(driver).finish();

        // confirmation
        String msg = new ConfirmationPage(driver).successMessage();
        Assert.assertTrue(msg.toLowerCase().contains("thank you"), "Expect 'Thank you' message");
    }
}
