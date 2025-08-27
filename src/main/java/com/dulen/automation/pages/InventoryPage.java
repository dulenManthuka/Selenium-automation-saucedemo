package com.dulen.automation.pages;

import com.dulen.automation.utils.Waits;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage {
    private final WebDriver driver;
    private final Waits waits;

    private final By title = By.cssSelector(".title");
    private final By sortSelect = By.cssSelector("[data-test='product_sort_container']");
    private final By addToCartButtons = By.cssSelector("button.btn_inventory");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By openCart = By.cssSelector(".shopping_cart_link");
    private final By itemPrices = By.cssSelector(".inventory_item_price");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver);
    }

    public String getTitle() {
        return waits.visible(title).getText();
    }

    public void sortBy(String visibleText) {
        new Select(waits.visible(sortSelect)).selectByVisibleText(visibleText);
    }

    public void addFirstNItems(int n) {
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        for (int i = 0; i < Math.min(n, buttons.size()); i++) {
            buttons.get(i).click();
        }
    }

    public int cartCount() {
        try {
            return Integer.parseInt(driver.findElement(cartBadge).getText());
        } catch (NoSuchElementException e) {
            return 0;
        }
    }

    public List<Double> getVisiblePrices() {
        return driver.findElements(itemPrices).stream()
                .map(el -> el.getText().replace("$",""))
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    public void goToCart() {
        waits.click(openCart);
    }
}

