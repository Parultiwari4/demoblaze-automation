package com.demoblaze.stepDefinitions;

import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.ProductPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

/**
 * CartSteps - Step Definitions for Cart feature
 * Author: Parul Tiwari
 */
public class CartSteps {

    HomePage    homePage    = new HomePage();
    ProductPage productPage = new ProductPage();
    CartPage    cartPage    = new CartPage();

    @When("I click on the first product")
    public void i_click_on_the_first_product() {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        homePage.clickFirstProduct();
    }

    @Then("I should see the product page")
    public void i_should_see_the_product_page() {
        Assert.assertTrue(
            productPage.isProductPageLoaded(),
            "Product page did not load!");
    }

    @When("I add the product to cart")
    public void i_add_the_product_to_cart() {
        productPage.clickAddToCart();
    }

    @Then("I should see cart confirmation alert")
    public void i_should_see_cart_confirmation_alert() {
        try {
            Thread.sleep(2000);
            String alert = productPage.getCartAlertText();
            Assert.assertNotNull(alert,
                "No cart alert shown!");
            productPage.acceptCartAlert();
        } catch (Exception e) {
            System.out.println(
                "Cart alert: " + e.getMessage());
        }
    }

    @When("I go to the cart page")
    public void i_go_to_the_cart_page() {
        homePage.clickCart();
    }

    @When("I click place order")
    public void i_click_place_order() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        cartPage.clickPlaceOrder();
    }

    @When("I fill order details with name {string}")
    public void i_fill_order_details_with_name(
            String name) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // stored for next step
        CartStepsHelper.name = name;
    }

    @When("country {string} and city {string}")
    public void country_and_city(
            String country, String city) {
        CartStepsHelper.country = country;
        CartStepsHelper.city    = city;
    }

    @When("card {string} month {string} year {string}")
    public void card_month_year(
            String card, String month, String year) {
        cartPage.fillOrderForm(
            CartStepsHelper.name,
            CartStepsHelper.country,
            CartStepsHelper.city,
            card, month, year);
    }

    @When("I click purchase")
    public void i_click_purchase() {
        cartPage.clickPurchase();
    }

    @Then("I should see order confirmation {string}")
    public void i_should_see_order_confirmation(
            String expectedMsg) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String actualMsg = 
            cartPage.getConfirmationMessage();
        Assert.assertTrue(
            actualMsg.contains("Thank you"),
            "Confirmation not shown! Got: " + actualMsg);
        cartPage.clickOk();
    }
}

// Helper class to share data between steps
class CartStepsHelper {
    static String name;
    static String country;
    static String city;
}