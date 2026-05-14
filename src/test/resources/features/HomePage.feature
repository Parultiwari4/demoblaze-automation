# =============================================
# Feature : Home Page
# Author  : Parul Tiwari
# Website : demoblaze.com
# =============================================

Feature: Home Page Functionality
  As a visitor
  I want to browse products on demoblaze
  So that I can find products to buy

  Background:
    Given I open the demoblaze website

  @smoke @home
  Scenario: Verify home page loads successfully
    Then I should see the brand name "PRODUCT STORE"
    And I should see products on the page

  @home
  Scenario: Browse phones category
    When I click on Phones category
    Then I should see products on the page

  @home
  Scenario: Browse laptops category
    When I click on Laptops category
    Then I should see products on the page

  @home
  Scenario: Browse monitors category
    When I click on Monitors category
    Then I should see products on the page