package com.saucedemo.pages;

import com.saucedemo.locators.ObjectRepository;
import com.saucedemo.utils.ActionUtils;
import com.saucedemo.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {
    private final WebDriver driver;
    private final WaitUtils waitUtils;
    private final ActionUtils actionUtils;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.actionUtils = new ActionUtils(driver);
    }

    public int getCartItemCount() {
        return driver.findElements(ObjectRepository.CART_ITEMS).size();
    }

    public void clickCheckout() {
        actionUtils.hoverAndClick(ObjectRepository.CHECKOUT_BUTTON);
    }

    public String submitEmptyCheckoutAndCaptureWarning() {
        clickCheckout();
        actionUtils.hoverAndClick(ObjectRepository.CONTINUE_CHECKOUT_BTN);
        return waitUtils.waitForVisible(ObjectRepository.CHECKOUT_ERROR_MSG).getText().trim();
    }

    public void fillCheckoutDetails(String firstName, String lastName, String postalCode) {
        WebElement fName = waitUtils.waitForVisible(ObjectRepository.FIRST_NAME_INPUT);
        fName.clear();
        fName.sendKeys(firstName);

        WebElement lName = waitUtils.waitForVisible(ObjectRepository.LAST_NAME_INPUT);
        lName.clear();
        lName.sendKeys(lastName);

        WebElement zip = waitUtils.waitForVisible(ObjectRepository.POSTAL_CODE_INPUT);
        zip.clear();
        zip.sendKeys(postalCode);

        actionUtils.hoverAndClick(ObjectRepository.CONTINUE_CHECKOUT_BTN);
    }

    public String finishOrderAndGetConfirmation() {
        actionUtils.hoverAndClick(ObjectRepository.FINISH_BUTTON);
        return waitUtils.waitForVisible(ObjectRepository.COMPLETE_HEADER).getText().trim();
    }
}
