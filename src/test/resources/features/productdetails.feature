Feature: Product Details Functionality

  As a Demo Web Shop customer
  I want to view product details
  So that I can verify product information before purchasing

  @regression @smoke
  Scenario: Verify product name
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    And the user opens the product "Health Book"
    Then the product details page should be displayed
    And the product name should be "Health Book"

  @regression
  Scenario: Verify product description
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    And the user opens the product "Health Book"
    Then the product description should be displayed

  @regression
  Scenario: Verify product price
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    And the user opens the product "Health Book"
    Then the product price should be "10.00"

  @regression
  Scenario: Verify product availability
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    And the user opens the product "Health Book"
    Then the product should be in stock

  @regression
  Scenario: Verify product image
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    And the user opens the product "Health Book"
    Then the product image should be displayed

  @regression @smoke
  Scenario: Add product to shopping cart
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    And the user opens the product "Health Book"
    And the user adds the product to the cart
    Then the product should be added to the cart successfully
    And the cart should contain 1 item