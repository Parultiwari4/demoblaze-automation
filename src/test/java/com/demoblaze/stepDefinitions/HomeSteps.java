package com.demoblaze.stepDefinitions;

import com.demoblaze.pages.HomePage;
import io.cucumber.java.en.*;
import org.testng.Assert;

/**
 * HomeSteps - Step Definitions for Home Page feature
 * Author: Parul Tiwari
 */
public class HomeSteps {

    HomePage homePage = new HomePage();

    @Then("I should see the brand name {string}")
    public void i_should_see_the_brand_name(
            String expectedBrand) {
        Assert.assertTrue(
            homePage.isHomePageLoaded(),
            "Home page not loaded!");
    }

    @Then("I should see products on the page")
    public void i_should_see_products_on_the_page() {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        int count = homePage.getProductCount();
        Assert.assertTrue(count > 0,
            "No products found on page!");
        System.out.println(
            "Products found on page: " + count);
    }

    @When("I click on Phones category")
    public void i_click_on_phones_category() {
        homePage.clickPhonesCategory();
    }

    @When("I click on Laptops category")
    public void i_click_on_laptops_category() {
        homePage.clickLaptopsCategory();
    }

    @When("I click on Monitors category")
    public void i_click_on_monitors_category() {
        homePage.clickMonitorsCategory();
    }
}
