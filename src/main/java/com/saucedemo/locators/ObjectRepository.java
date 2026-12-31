package com.saucedemo.locators;

import org.openqa.selenium.By;

public final class ObjectRepository {
    private ObjectRepository() {}

    // Login Page Locators
    public static final By USERNAME_INPUT = By.id("user-name");
    public static final By PASSWORD_INPUT = By.id("password");
    public static final By LOGIN_BUTTON = By.id("login-button");
    public static final By LOGIN_ERROR_MESSAGE = By.cssSelector("h3[data-test='error']");

    // Inventory (Home) Page Locators
    public static final By APP_LOGO = By.className("app_logo");
    public static final By BURGER_MENU_BUTTON = By.id("react-burger-menu-btn");
    public static final By ALL_ITEMS_SIDEBAR_LINK = By.id("inventory_sidebar_link");
    public static final By ABOUT_SIDEBAR_LINK = By.id("about_sidebar_link");
    public static final By SORT_DROPDOWN = By.cssSelector("select[data-test='product-sort-container']");
    public static final By INVENTORY_ITEMS = By.className("inventory_item");
    public static final By INVENTORY_ITEM_NAMES = By.className("inventory_item_name");
    public static final By INVENTORY_ITEM_PRICES = By.className("inventory_item_price");
    public static final By BACKPACK_ADD_TO_CART_BTN = By.id("add-to-cart-sauce-labs-backpack");
    public static final By BACKPACK_REMOVE_BTN = By.id("remove-sauce-labs-backpack");
    public static final By SHOPPING_CART_LINK = By.className("shopping_cart_link");
    public static final By SHOPPING_CART_BADGE = By.className("shopping_cart_badge");

    // Footer & Social Links (External Windows)
    public static final By FOOTER_CONTAINER = By.className("footer");
    public static final By FOOTER_COPY_TEXT = By.className("footer_copy");
    public static final By TWITTER_SOCIAL_LINK = By.cssSelector("li.social_twitter a");
    public static final By LINKEDIN_SOCIAL_LINK = By.cssSelector("li.social_linkedin a");

    // Product Details Page Locators
    public static final By PDP_ITEM_NAME = By.cssSelector(".inventory_details_name");
    public static final By PDP_ITEM_PRICE = By.cssSelector(".inventory_details_price");
    public static final By BACK_TO_PRODUCTS_BTN = By.id("back-to-products");

    // Cart & Checkout Locators
    public static final By CART_ITEMS = By.className("cart_item");
    public static final By CHECKOUT_BUTTON = By.id("checkout");
    public static final By FIRST_NAME_INPUT = By.id("first-name");
    public static final By LAST_NAME_INPUT = By.id("last-name");
    public static final By POSTAL_CODE_INPUT = By.id("postal-code");
    public static final By CONTINUE_CHECKOUT_BTN = By.id("continue");
    public static final By CHECKOUT_ERROR_MSG = By.cssSelector("h3[data-test='error']");
    public static final By FINISH_BUTTON = By.id("finish");
    public static final By COMPLETE_HEADER = By.className("complete-header");
}
