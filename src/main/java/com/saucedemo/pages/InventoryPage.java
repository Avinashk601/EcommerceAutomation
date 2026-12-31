package com.saucedemo.pages;

import com.saucedemo.locators.ObjectRepository;
import com.saucedemo.utils.ActionUtils;
import com.saucedemo.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.*;

public class InventoryPage {
    private final WebDriver driver;
    private final WaitUtils waitUtils;
    private final ActionUtils actionUtils;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.actionUtils = new ActionUtils(driver);
    }

    public boolean isInventoryHomeDisplayed() {
        return waitUtils.waitForVisible(ObjectRepository.APP_LOGO).isDisplayed()
                && driver.getCurrentUrl().contains("inventory.html");
    }

    public List<String> getSortDropdownOptions() {
        return actionUtils.getDropdownOptions(ObjectRepository.SORT_DROPDOWN);
    }

    public String selectSortOption(String visibleText) {
        return actionUtils.selectDropdownByVisibleText(ObjectRepository.SORT_DROPDOWN, visibleText);
    }

    // Retrieve all product titles into a List
    public List<String> getAllProductNames() {
        List<WebElement> elements = waitUtils.waitForAllVisible(ObjectRepository.INVENTORY_ITEM_NAMES);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText().trim());
        }
        return names;
    }

    // Retrieve product names and numeric prices into a LinkedHashMap
    public Map<String, Double> getProductPriceMap() {
        List<WebElement> names = waitUtils.waitForAllVisible(ObjectRepository.INVENTORY_ITEM_NAMES);
        List<WebElement> prices = waitUtils.waitForAllVisible(ObjectRepository.INVENTORY_ITEM_PRICES);
        Map<String, Double> priceMap = new LinkedHashMap<>();

        int count = Math.min(names.size(), prices.size());
        for (int i = 0; i < count; i++) {
            String title = names.get(i).getText().trim();
            double price = Double.parseDouble(prices.get(i).getText().replace("$", "").trim());
            priceMap.put(title, price);
        }
        return priceMap;
    }

    // Search/filter matching products in retrieved catalog using Java Collections
    public List<String> searchProductsByKeyword(String keyword) {
        List<String> matched = new ArrayList<>();
        for (String name : getAllProductNames()) {
            if (name.toLowerCase().contains(keyword.toLowerCase())) {
                matched.add(name);
            }
        }
        return matched;
    }

    public ProductDetailsPage openProductByName(String productName) {
        List<WebElement> items = waitUtils.waitForAllVisible(ObjectRepository.INVENTORY_ITEM_NAMES);
        for (WebElement item : items) {
            if (item.getText().trim().equalsIgnoreCase(productName)) {
                actionUtils.hoverAndClickElement(item);
                return new ProductDetailsPage(driver);
            }
        }
        throw new NoSuchElementException("Product not found: " + productName);
    }

    public void addBackpackToCart() {
        actionUtils.hoverAndClick(ObjectRepository.BACKPACK_ADD_TO_CART_BTN);
    }

    public boolean isBackpackAddedStateDisplayed() {
        return waitUtils.isElementPresent(ObjectRepository.BACKPACK_REMOVE_BTN)
                && waitUtils.waitForVisible(ObjectRepository.SHOPPING_CART_BADGE).getText().equals("1");
    }

    public CartPage openShoppingCart() {
        actionUtils.hoverAndClick(ObjectRepository.SHOPPING_CART_LINK);
        return new CartPage(driver);
    }

    public void scrollDownToFooter() {
        actionUtils.scrollToBottom();
        actionUtils.scrollIntoView(ObjectRepository.FOOTER_CONTAINER);
    }

    public String getFooterCopyrightText() {
        return waitUtils.waitForVisible(ObjectRepository.FOOTER_COPY_TEXT).getText().trim();
    }

    public void openLinkedInInNewWindow() {
        scrollDownToFooter();
        int beforeCount = driver.getWindowHandles().size();
        actionUtils.hoverAndClick(ObjectRepository.LINKEDIN_SOCIAL_LINK);
        waitUtils.waitForNewWindow(beforeCount);
    }

    public InventoryPage navigateBackToHomeViaSidebar() {
        actionUtils.hoverAndClick(ObjectRepository.BURGER_MENU_BUTTON);
        actionUtils.hoverAndClick(ObjectRepository.ALL_ITEMS_SIDEBAR_LINK);
        return this;
    }
}