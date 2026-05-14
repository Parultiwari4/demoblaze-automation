package com.demoblaze.pages;

import com.demoblaze.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * BasePage - Parent class for all Page Objects
 * Contains all reusable Selenium + JavaScript actions
 * Author: Parul Tiwari
 */
public class BasePage {

    public WebDriver driver;
    public WebDriverWait wait;
    public JavascriptExecutor js;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait   = new WebDriverWait(driver, 
                          Duration.ofSeconds(15));
        this.js     = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    // Click element
    public void click(By locator) {
        wait.until(ExpectedConditions
            .elementToBeClickable(locator)).click();
    }

    // Click using JavaScript (for tricky elements)
    public void jsClick(By locator) {
        WebElement el = wait.until(ExpectedConditions
            .elementToBeClickable(locator));
        js.executeScript("arguments[0].click();", el);
    }

    // Type text
    public void type(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions
            .visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(text);
    }

    // Get text
    public String getText(By locator) {
        return wait.until(ExpectedConditions
            .visibilityOfElementLocated(locator)).getText();
    }

    // Check if element is visible
    public boolean isDisplayed(By locator) {
        try {
            return wait.until(ExpectedConditions
                .visibilityOfElementLocated(locator))
                .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Navigate to URL
    public void navigateTo(String url) {
        driver.get(url);
    }

    // Scroll to element using JavaScript
    public void scrollToElement(By locator) {
        WebElement el = driver.findElement(locator);
        js.executeScript(
            "arguments[0].scrollIntoView(true);", el);
    }

    // Get page title
    public String getPageTitle() {
        return driver.getTitle();
    }

    // Accept browser alert
    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    // Get alert text
    public String getAlertText() {
        wait.until(ExpectedConditions.alertIsPresent());
        return driver.switchTo().alert().getText();
    }
}
