package com.saucedemo.pages;

import com.saucedemo.locators.ObjectRepository;
import com.saucedemo.utils.ActionUtils;
import com.saucedemo.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private final WebDriver driver;
    private final WaitUtils waitUtils;
    private final ActionUtils actionUtils;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.actionUtils = new ActionUtils(driver);
    }

    public boolean isLoginButtonDisplayed() {
        return waitUtils.waitForVisible(ObjectRepository.LOGIN_BUTTON).isDisplayed();
    }

    public InventoryPage loginAsValidUser(String username, String password) {
        WebElement userField = waitUtils.waitForVisible(ObjectRepository.USERNAME_INPUT);
        userField.clear();
        userField.sendKeys(username);

        WebElement passField = waitUtils.waitForVisible(ObjectRepository.PASSWORD_INPUT);
        passField.clear();
        passField.sendKeys(password);

        actionUtils.hoverAndClick(ObjectRepository.LOGIN_BUTTON);
        return new InventoryPage(driver);
    }

    public String loginExpectingWarning(String username, String password) {
        WebElement userField = waitUtils.waitForVisible(ObjectRepository.USERNAME_INPUT);
        userField.clear();
        userField.sendKeys(username);

        WebElement passField = waitUtils.waitForVisible(ObjectRepository.PASSWORD_INPUT);
        passField.clear();
        passField.sendKeys(password);

        actionUtils.hoverAndClick(ObjectRepository.LOGIN_BUTTON);
        return waitUtils.waitForVisible(ObjectRepository.LOGIN_ERROR_MESSAGE).getText().trim();
    }
}
