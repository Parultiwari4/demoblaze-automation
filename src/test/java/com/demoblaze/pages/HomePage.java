package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * HomePage - Page Object for Demoblaze Home Page
 * URL: https://www.demoblaze.com
 * Author: Parul Tiwari
 */
public class HomePage extends BasePage {

    // Locators
    private By loginLink     = By.id("login2");
    private By signupLink    = By.id("signin2");
    private By cartLink      = By.id("cartur");
    private By navbarBrand   = By.cssSelector(".navbar-brand");
    private By productItems  = By.cssSelector(".card-title a");
    private By categoryPhone = By.xpath(
        "//a[contains(text(),'Phones')]");
    private By categoryLaptop = By.xpath(
        "//a[contains(text(),'Laptops')]");
    private By categoryMonitor = By.xpath(
        "//a[contains(text(),'Monitors')]");

    // Actions

    // Click Login link on navbar
    public void clickLogin() {
        click(loginLink);
    }

    // Click Signup link on navbar
    public void clickSignup() {
        click(signupLink);
    }

    // Click Cart link on navbar
    public void clickCart() {
        click(cartLink);
    }

    // Get website brand name
    public String getBrandName() {
        return getText(navbarBrand);
    }

    // Check home page loaded
    public boolean isHomePageLoaded() {
        return isDisplayed(navbarBrand);
    }

    // Get all product names on page
    public List<WebElement> getAllProducts() {
        return driver.findElements(productItems);
    }

    // Click first product
    public void clickFirstProduct() {
        List<WebElement> products = getAllProducts();
        if (!products.isEmpty()) {
            scrollToElement(productItems);
            products.get(0).click();
        }
    }

    // Click specific product by name
    public void clickProductByName(String productName) {
        By product = By.xpath(
            "//a[contains(text(),'" + productName + "')]");
        scrollToElement(product);
        click(product);
    }

    // Click Phones category
    public void clickPhonesCategory() {
        click(categoryPhone);
    }

    // Click Laptops category
    public void clickLaptopsCategory() {
        click(categoryLaptop);
    }

    // Click Monitors category
    public void clickMonitorsCategory() {
        click(categoryMonitor);
    }

    // Get count of products displayed
    public int getProductCount() {
        return getAllProducts().size();
    }
}