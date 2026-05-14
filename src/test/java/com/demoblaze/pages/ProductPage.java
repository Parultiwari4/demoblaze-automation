package com.demoblaze.pages;

import org.openqa.selenium.By;

/**
 * ProductPage - Page Object for Product Detail Page
 * Author: Parul Tiwari
 */
public class ProductPage extends BasePage {

    // Locators
    private By productName    = By.cssSelector(".name");
    private By productPrice   = By.cssSelector(".price-container");
    private By addToCartBtn   = By.xpath(
        "//a[contains(text(),'Add to cart')]");
    

    // Actions

    // Get product name
    public String getProductName() {
        return getText(productName);
    }

    // Get product price
    public String getProductPrice() {
        return getText(productPrice);
    }

    // Click Add to Cart
    public void clickAddToCart() {
        jsClick(addToCartBtn);
    }

    // Handle alert after adding to cart
    public String getCartAlertText() {
        return getAlertText();
    }

    // Accept cart alert
    public void acceptCartAlert() {
        acceptAlert();
    }

    // Check product page loaded
    public boolean isProductPageLoaded() {
        return isDisplayed(productName) &&
               isDisplayed(addToCartBtn);
    }
}