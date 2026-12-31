package com.saucedemo.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.*;

public class ActionUtils {
    private static final Logger log = LogManager.getLogger(ActionUtils.class);
    private final WebDriver driver;
    private final Actions actions;
    private final WaitUtils waitUtils;

    public ActionUtils(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.waitUtils = new WaitUtils(driver);
    }

    public void hoverAndClick(By locator) {
        WebElement element = waitUtils.waitForClickable(locator);
        actions.moveToElement(element).pause(Duration.ofMillis(2000)).click().build().perform();
        log.info("Performed Actions hover & click on: {}", locator);
    }

    public void hoverAndClickElement(WebElement element) {
        actions.moveToElement(element).pause(Duration.ofMillis(2000)).click().build().perform();
        log.info("Performed Actions hover & click on WebElement");
    }

    public void doubleClickElement(By locator) {
        WebElement element = waitUtils.waitForVisible(locator);
        actions.moveToElement(element).doubleClick().build().perform();
        log.info("Performed double click on: {}", locator);
    }

    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        log.info("Scrolled down to bottom of web page");
    }

    public void scrollIntoView(By locator) {
        WebElement element = waitUtils.waitForVisible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
        log.info("Scrolled element into view: {}", locator);
    }

    public List<String> getDropdownOptions(By dropdownLocator) {
        Select select = new Select(waitUtils.waitForVisible(dropdownLocator));
        List<String> options = new ArrayList<>();
        for (WebElement option : select.getOptions()) {
            options.add(option.getText().trim());
        }
        log.info("Retrieved dropdown options: {}", options);
        return options;
    }

    public String selectDropdownByVisibleText(By dropdownLocator, String visibleText) {
        WebElement dropdown = waitUtils.waitForClickable(dropdownLocator);
        Select select = new Select(dropdown);
        select.selectByVisibleText(visibleText);

        WebElement refreshedDropdown = waitUtils.waitForVisible(dropdownLocator);
        String selected = new Select(refreshedDropdown).getFirstSelectedOption().getText().trim();
        log.info("Selected dropdown option: {}", selected);
        return selected;
    }

    public String switchToChildWindow(String parentHandle) {
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(parentHandle)) {
                driver.switchTo().window(handle);
                log.info("Switched focus to child browser window: {}", handle);
                return handle;
            }
        }
        throw new NoSuchWindowException("No child browser window found");
    }
}