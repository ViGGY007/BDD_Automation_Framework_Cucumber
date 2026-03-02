Feature: Shopping Cart Functionality

  Background:
    Given the user is on the login page
    And the user logs in with valid credentials
    And the user should be redirected to the products page

  @smoke @cart
  Scenario: Add item to cart updates badge count
    When the user adds the backpack to the cart
    Then the cart badge should show "1"

  @regression @cart
  Scenario: Cart contains correct item after adding
    When the user adds the backpack to the cart
    And the user navigates to the cart
    Then the cart should contain 1 item(s)