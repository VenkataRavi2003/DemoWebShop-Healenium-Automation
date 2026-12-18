Feature: User Login

  As a registered customer
  I want to log in to Demo Web Shop
  So that I can access my account

  @regression @smoke @positive
  Scenario: Login with valid credentials
    Given the user is on the login page
    When the user logs in with valid credentials
    Then the user should be logged in successfully

  @regression @negative
  Scenario: Login with invalid password
    Given the user is on the login page
    When the user logs in with an invalid password
    Then the login should display an error message

  @regression @negative
  Scenario: Login with unregistered email
    Given the user is on the login page
    When the user logs in with an unregistered email
    Then the login should display an error message
