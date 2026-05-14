# =============================================
# Feature : Cart & Checkout
# Author  : Parul Tiwari
# Website : demoblaze.com
# =============================================

Feature: Cart and Checkout
  As a logged in user
  I want to add products to cart
  So that I can place an order

  Background:
    Given I open the demoblaze website

  @smoke @cart
  Scenario: Add product to cart successfully
    When I click on the first product
    Then I should see the product page
    When I add the product to cart
    Then I should see cart confirmation alert

  @cart @checkout
  Scenario: Complete end to end purchase
    When I click on the first product
    And I add the product to cart
    And I go to the cart page
    And I click place order
    And I fill order details with name "Parul Tiwari"
    And country "India" and city "Delhi"
    And card "1234567890" month "05" year "2026"
    And I click purchase
    Then I should see order confirmation "Thank you for your purchase!"