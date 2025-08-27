package com.dulen.automation.tests;

import com.dulen.automation.core.BaseTest;
import com.dulen.automation.pages.InventoryPage;
import com.dulen.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingTests extends BaseTest {

    @Test(description="Verify Price (low to high) sorting works")
    public void sortLowToHigh() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        InventoryPage inv = new InventoryPage(driver);

        inv.sortBy("Price (low to high)");
        List<Double> prices = inv.getVisiblePrices();

        List<Double> sorted = new ArrayList<>(prices);
        Collections.sort(sorted);

        Assert.assertEquals(prices, sorted, "Prices should be sorted low to high");
    }
}
