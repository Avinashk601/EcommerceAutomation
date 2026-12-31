package com.saucedemo.tests;

import com.aventstack.extentreports.Status;
import com.saucedemo.base.BaseTest;
import com.saucedemo.config.ConfigReader;
import com.saucedemo.listeners.ExtentListener;
import com.saucedemo.pages.*;
import com.saucedemo.utils.ActionUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SauceDemoFlowTest extends BaseTest {

    @Test(priority = 1, description = "Scenario 1: Dropdown sorting, product search filtering, and storing retrieved data in Java Collections")
    public void verifyDropdownSortSearchAndDataRetrieval() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsValidUser(
                ConfigReader.get("username"), ConfigReader.get("password"));
        Assert.assertTrue(inventoryPage.isInventoryHomeDisplayed(), "Inventory home page should load after login");

        List<String> sortOptions = inventoryPage.getSortDropdownOptions();
        Assert.assertEquals(sortOptions.size(), 4, "Sort dropdown should have 4 options");

        String selectedOption = inventoryPage.selectSortOption(ConfigReader.get("sortOption"));
        Assert.assertEquals(selectedOption, ConfigReader.get("sortOption"));

        Map<String, Double> productPriceMap = inventoryPage.getProductPriceMap();
        List<Double> sortedPrices = new ArrayList<>(productPriceMap.values());
        List<String> searchedProducts = inventoryPage.searchProductsByKeyword(ConfigReader.get("searchKeyword"));

        ExtentListener.getTest().log(Status.INFO, "Dropdown options: " + sortOptions);
        ExtentListener.getTest().log(Status.INFO, "Product-Price Map (Low to High): " + productPriceMap);
        ExtentListener.getTest().log(Status.INFO, "Search matches for '" + ConfigReader.get("searchKeyword") + "': " + searchedProducts);

        Assert.assertEquals(productPriceMap.size(), 6, "All 6 SauceDemo products should be retrieved");
        Assert.assertTrue(sortedPrices.get(0) <= sortedPrices.get(sortedPrices.size() - 1), "Prices should be sorted low to high");
        Assert.assertFalse(searchedProducts.isEmpty(), "Search keyword should match at least one product");
    }

    @Test(priority = 2, description = "Scenario 2: Capture warning messages on locked-out login and incomplete checkout form")
    public void verifyCapturingWarningMessages() {
        LoginPage loginPage = new LoginPage(driver);
        String loginWarning = loginPage.loginExpectingWarning(
                ConfigReader.get("lockedUsername"), ConfigReader.get("password"));

        log.info("Captured login warning: {}", loginWarning);
        ExtentListener.getTest().log(Status.INFO, "Locked-out Login Warning: " + loginWarning);
        Assert.assertTrue(loginWarning.contains("Sorry, this user has been locked out"), "Expected locked-out warning message");

        InventoryPage inventoryPage = loginPage.loginAsValidUser(
                ConfigReader.get("username"), ConfigReader.get("password"));
        inventoryPage.addBackpackToCart();
        CartPage cartPage = inventoryPage.openShoppingCart();

        String checkoutWarning = cartPage.submitEmptyCheckoutAndCaptureWarning();
        log.info("Captured checkout warning: {}", checkoutWarning);
        ExtentListener.getTest().log(Status.INFO, "Checkout Validation Warning: " + checkoutWarning);
        Assert.assertTrue(checkoutWarning.contains("First Name is required"), "Expected First Name required warning");
    }

    @Test(priority = 3, description = "Scenario 3: Handle multiple browser windows from footer social link and return to main window")
    public void verifyMultipleBrowserWindowsHandling() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsValidUser(
                ConfigReader.get("username"), ConfigReader.get("password"));

        String parentWindow = driver.getWindowHandle();
        inventoryPage.openLinkedInInNewWindow();

        ActionUtils actionUtils = new ActionUtils(driver);
        String childWindow = actionUtils.switchToChildWindow(parentWindow);
        String childUrl = driver.getCurrentUrl();

        ExtentListener.getTest().log(Status.INFO, "Switched to child window URL: " + childUrl);
        Assert.assertNotEquals(childWindow, parentWindow, "Focus should switch to child browser window");
        Assert.assertTrue(childUrl.toLowerCase().contains("linkedin"), "Child tab should open LinkedIn");

        driver.close();
        driver.switchTo().window(parentWindow);
        Assert.assertEquals(driver.getWindowHandle(), parentWindow, "Focus should return to parent SauceDemo window");
        Assert.assertTrue(inventoryPage.isInventoryHomeDisplayed(), "SauceDemo inventory page should remain active");
    }

    @Test(priority = 4, description = "Scenario 4: Validation checks for element presence, button toggle state, and end-to-end order flow")
    public void verifyElementPresenceAndStateChecks() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button must be present before login");

        InventoryPage inventoryPage = loginPage.loginAsValidUser(
                ConfigReader.get("username"), ConfigReader.get("password"));

        Assert.assertFalse(inventoryPage.isBackpackAddedStateDisplayed(), "Remove button & badge should not exist initially");
        inventoryPage.addBackpackToCart();
        Assert.assertTrue(inventoryPage.isBackpackAddedStateDisplayed(), "Button state should change to Remove and cart badge to 1");

        CartPage cartPage = inventoryPage.openShoppingCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should contain 1 item");

        cartPage.clickCheckout();
        cartPage.fillCheckoutDetails(
                ConfigReader.get("firstName"),
                ConfigReader.get("lastName"),
                ConfigReader.get("postalCode"));
        String confirmation = cartPage.finishOrderAndGetConfirmation();

        ExtentListener.getTest().log(Status.INFO, "Order completion message: " + confirmation);
        Assert.assertEquals(confirmation, "Thank you for your order!");
    }

    @Test(priority = 5, description = "Scenario 5: Scroll down web page and verify footer visibility & text")
    public void verifyScrollDownAndFooterVisibility() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsValidUser(
                ConfigReader.get("username"), ConfigReader.get("password"));

        inventoryPage.scrollDownToFooter();
        String footerText = inventoryPage.getFooterCopyrightText();

        ExtentListener.getTest().log(Status.INFO, "Retrieved Footer Text: " + footerText);
        Assert.assertTrue(footerText.contains("Sauce Labs"), "Footer copyright text should be visible after scrolling down");
    }

    @Test(priority = 6, description = "Scenario 6: Navigate to product details page and navigate back to home page")
    public void verifyNavigateBackToHomePage() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginAsValidUser(
                ConfigReader.get("username"), ConfigReader.get("password"));

        ProductDetailsPage detailsPage = inventoryPage.openProductByName("Sauce Labs Backpack");
        Assert.assertEquals(detailsPage.getProductTitle(), "Sauce Labs Backpack");
        Assert.assertTrue(detailsPage.isBackButtonPresent(), "Back to products button should be present");

        InventoryPage returnedHome = detailsPage.navigateBackToProductsHome();
        Assert.assertTrue(returnedHome.isInventoryHomeDisplayed(), "Should navigate back to Inventory home page");

        returnedHome.openShoppingCart();
        returnedHome.navigateBackToHomeViaSidebar();
        Assert.assertTrue(returnedHome.isInventoryHomeDisplayed(), "Sidebar All Items should navigate back to Inventory home page");
    }
}
