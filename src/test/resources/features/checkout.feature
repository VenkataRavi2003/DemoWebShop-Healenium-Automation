Feature: Checkout

  @regression @smoke @positive
  Scenario: Complete checkout using Cash On Delivery
    Given the user is on the login page
    When the user logs in with valid credentials
    And the user is on the Demo Web Shop homepage
    And the user searches for product "book"
    And the user opens the product "Health Book"
    And the user adds the product to the cart
    And the user opens the shopping cart
    And the user accepts the terms of service
    And the user proceeds to checkout
    And the user continues the billing address
    And the user selects in-store pickup
    And the user continues the shipping address
    And the user continues the payment method
    And the user continues the payment information
    And the user confirms the order
    Then the order should be successfully processed
    And an order number should be generated