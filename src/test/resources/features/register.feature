
@registration
Feature: User Registration

  As a new customer
  I want to register on Demo Web Shop
  So that I can create an account

  @regression @smoke @positive
  Scenario: Successful registration with valid details
    Given the user is on the registration page
    When the user registers with valid details
    Then the registration should be successful

   @regression @negative
  Scenario: Registration with an already registered email
    Given the user is on the registration page
    When the user registers with an already registered email
    Then the registration should display an email already exists message
