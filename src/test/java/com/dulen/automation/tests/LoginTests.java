package com.dulen.automation.tests;

import com.dulen.automation.core.BaseTest;
import com.dulen.automation.pages.InventoryPage;
import com.dulen.automation.pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.*;

@Epic("SauceDemo")
@Feature("Authentication")
public class LoginTests extends BaseTest {

    @Test(description="Valid user can login")
    @Story("Happy path login")
    public void validLogin() {
        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");
        InventoryPage inv = new InventoryPage(driver);
        Assert.assertEquals(inv.getTitle(), "Products", "Should land on inventory page");
    }

    @DataProvider
    public Object[][] badUsers() {
        return new Object[][]{
                {"locked_out_user", "secret_sauce"},
                {"standard_user", "wrong"},
                {"", ""}
        };
    }

    @Test(description="Shows error for invalid users", dataProvider = "badUsers")
    @Story("Negative login")
    public void invalidLogin(String user, String pass) {
        LoginPage login = new LoginPage(driver);
        login.login(user, pass);
        String error = login.getError();
        Assert.assertNotNull(error, "Error should be displayed");
    }
}

