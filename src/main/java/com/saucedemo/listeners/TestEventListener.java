package com.saucedemo.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TestEventListener implements WebDriverListener {
    private static final Logger log = LogManager.getLogger(TestEventListener.class);

    @Override
    public void beforeClick(WebElement element) {
        log.debug("WebDriver Event - Before clicking element: {}", element);
    }

    @Override
    public void afterClick(WebElement element) {
        log.info("WebDriver Event - Element clicked");
    }

    @Override
    public void beforeFindElement(WebDriver driver, By locator) {
        log.debug("WebDriver Event - Locating element: {}", locator);
    }

    @Override
    public void afterGet(WebDriver driver, String url) {
        log.info("WebDriver Event - Navigated to URL: {}", url);
    }

    @Override
    public void onError(Object target, Method method, Object[] args, InvocationTargetException e) {
        log.error("WebDriver Event Error in {}: {}", method.getName(), e.getTargetException().getMessage());
    }
}
