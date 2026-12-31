package com.saucedemo.pages;

import com.saucedemo.locators.ObjectRepository;
import com.saucedemo.utils.ActionUtils;
import com.saucedemo.utils.WaitUtils;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage {
    private final WebDriver driver;
    private final WaitUtils waitUtils;
    private final ActionUtils actionUtils;

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.actionUtils = new ActionUtils(driver);
    }

    public String getProductTitle() {
        return waitUtils.waitForVisible(ObjectRepository.PDP_ITEM_NAME).getText().trim();
    }

    public String getProductPrice() {
        return waitUtils.waitForVisible(ObjectRepository.PDP_ITEM_PRICE).getText().trim();
    }

    public boolean isBackButtonPresent() {
        return waitUtils.isElementPresent(ObjectRepository.BACK_TO_PRODUCTS_BTN)
                && waitUtils.waitForVisible(ObjectRepository.BACK_TO_PRODUCTS_BTN).isDisplayed();
    }

    public InventoryPage navigateBackToProductsHome() {
        actionUtils.hoverAndClick(ObjectRepository.BACK_TO_PRODUCTS_BTN);
        return new InventoryPage(driver);
    }
}
