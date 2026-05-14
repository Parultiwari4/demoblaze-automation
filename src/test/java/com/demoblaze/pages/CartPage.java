package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * CartPage - Page Object for Cart Page
 * Author: Parul Tiwari
 */
public class CartPage extends BasePage {

    // Locators
    private By cartItems      = By.cssSelector(
        "#tbodyid tr");
    private By placeOrderBtn  = By.cssSelector(
        ".btn-success");
    private By nameField      = By.id("name");
    private By countryField   = By.id("country");
    private By cityField      = By.id("city");
    private By cardField      = By.id("card");
    private By monthField     = By.id("month");
    private By yearField      = By.id("year");
    private By purchaseBtn    = By.xpath(
        "//button[text()='Purchase']");
    private By confirmMsg     = By.cssSelector(
        ".sweet-alert h2");
    private By okButton       = By.cssSelector(
        ".confirm");
    private By totalPrice     = By.id("totalp");

    // Actions

    // Get number of items in cart
    public int getCartItemCount() {
        List<WebElement> items = 
            driver.findElements(cartItems);
        return items.size();
    }

    // Get total price
    public String getTotalPrice() {
        return getText(totalPrice);
    }

    // Click Place Order
    public void clickPlaceOrder() {
        click(placeOrderBtn);
    }

    // Fill order form
    public void fillOrderForm(String name, 
            String country, String city,
            String card, String month, String year) {
        type(nameField,    name);
        type(countryField, country);
        type(cityField,    city);
        type(cardField,    card);
        type(monthField,   month);
        type(yearField,    year);
    }

    // Click Purchase button
    public void clickPurchase() {
        click(purchaseBtn);
    }

    // Get confirmation message
    public String getConfirmationMessage() {
        return getText(confirmMsg);
    }

    // Click OK on confirmation
    public void clickOk() {
        click(okButton);
    }

    // Check if cart page loaded
    public boolean isCartPageLoaded() {
        return isDisplayed(placeOrderBtn);
    }
}
