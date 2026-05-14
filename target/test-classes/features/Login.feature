# =============================================
# Feature : Login
# Author  : Parul Tiwari
# Website : demoblaze.com
# =============================================

Feature: User Login on Demoblaze
  As a registered user
  I want to login to demoblaze website
  So that I can shop and place orders

  Background:
    Given I open the demoblaze website

  @smoke @login
  Scenario: Successful login with valid credentials
    When I click on login link
    And I enter login username "parultiwari"
    And I enter login password "parul123"
    And I click the login button
    Then I should see welcome message "Welcome parultiwari"

  @login @negative
  Scenario: Login with wrong password
    When I click on login link
    And I enter login username "parultiwari"
    And I enter login password "wrongpass"
    And I click the login button
    Then I should see an alert message

  @login @negative
  Scenario: Login with empty username
    When I click on login link
    And I enter login username ""
    And I enter login password "parul123"
    And I click the login button
    Then I should see an alert message