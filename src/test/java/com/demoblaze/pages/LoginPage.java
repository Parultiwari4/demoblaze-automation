package com.demoblaze.pages;

import org.openqa.selenium.By;

/**
 * LoginPage - Page Object for Login Modal
 * Author: Parul Tiwari
 */
public class LoginPage extends BasePage {

    // Locators
    private By usernameField  = By.id("loginusername");
    private By passwordField  = By.id("loginpassword");
    private By loginButton    = By.xpath(
        "//button[text()='Log in']");
    private By loginModal     = By.id("logInModal");
    private By welcomeUser    = By.id("nameofuser");

    // Actions

    // Enter username
    public void enterUsername(String username) {
        type(usernameField, username);
    }

    // Enter password
    public void enterPassword(String password) {
        type(passwordField, password);
    }

    // Click Login button
    public void clickLoginButton() {
        click(loginButton);
    }

    // Full login action
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    // Check if login modal is displayed
    public boolean isLoginModalDisplayed() {
        return isDisplayed(loginModal);
    }

    // Check if user is logged in
    public boolean isUserLoggedIn() {
        return isDisplayed(welcomeUser);
    }

    // Get welcome message text
    public String getWelcomeMessage() {
        return getText(welcomeUser);
    }
}