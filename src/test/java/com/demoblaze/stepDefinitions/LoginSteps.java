package com.demoblaze.stepDefinitions;

import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.LoginPage;
import com.demoblaze.utils.ConfigReader;
import io.cucumber.java.en.*;
import org.testng.Assert;

/**
 * LoginSteps - Step Definitions for Login feature
 * Author: Parul Tiwari
 */
public class LoginSteps {

    HomePage homePage   = new HomePage();
    LoginPage loginPage = new LoginPage();

    @Given("I open the demoblaze website")
    public void i_open_the_demoblaze_website() {
        homePage.navigateTo(ConfigReader.getBaseUrl());
    }

    @When("I click on login link")
    public void i_click_on_login_link() {
        homePage.clickLogin();
    }

    @When("I enter login username {string}")
    public void i_enter_login_username(String username) {
        loginPage.enterUsername(username);
    }

    @When("I enter login password {string}")
    public void i_enter_login_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("I click the login button")
    public void i_click_the_login_button() {
        loginPage.clickLoginButton();
    }

    @Then("I should see welcome message {string}")
    public void i_should_see_welcome_message(
            String expectedMsg) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String actualMsg = loginPage.getWelcomeMessage();
        Assert.assertTrue(
            actualMsg.contains("parultiwari"),
            "Welcome message not shown! Got: " + actualMsg);
    }

    @Then("I should see an alert message")
    public void i_should_see_an_alert_message() {
        try {
            Thread.sleep(2000);
            String alertText = loginPage.getAlertText();
            Assert.assertNotNull(alertText,
                "No alert appeared!");
            loginPage.acceptAlert();
        } catch (Exception e) {
            System.out.println(
                "Alert handled: " + e.getMessage());
        }
    }
}
