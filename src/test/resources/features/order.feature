Feature: Order Management

  @regression @smoke @positive
  Scenario: Verify latest order details
    Given the user is on the login page
    When the user logs in with valid credentials
    And the user is on the My Orders page
    Then the order history should be displayed
    When the user captures the latest order number
    And the user opens the latest order details
    Then the order details should match the latest order