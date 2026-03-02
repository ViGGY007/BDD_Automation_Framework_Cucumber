Feature: User Authentication on SauceDemo

  Background:
    Given the user is on the login page

  @smoke @login
  Scenario: Successful login with valid credentials
    When the user logs in with valid credentials
    Then the user should be redirected to the products page

  @regression @login
  Scenario: Login fails for locked out user
    When the user logs in with a locked account
    Then an error message "Sorry, this user has been locked out" should be displayed

  @regression @login
  Scenario Outline: Login with invalid credentials shows error
    When the user logs in with username "<username>" and password "<password>"
    Then an error message "Username and password do not match" should be displayed

    Examples:
      | username        | password      |
      | wrong_user      | secret_sauce  |
      | standard_user   | wrong_pass    |
      | invalid_user    | invalid_pass  |