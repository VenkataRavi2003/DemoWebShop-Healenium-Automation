Feature: Shopping Cart

  @regression @smoke @positive
  Scenario: Verify product in shopping cart
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    And the user opens the product "Health Book"
    And the user adds the product to the cart
    And the user opens the shopping cart
    Then the shopping cart page should display the product "Health Book"

  @regression @positive
  Scenario: Update product quantity in shopping cart
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    And the user opens the product "Health Book"
    And the user adds the product to the cart
    And the user opens the shopping cart
    Then the product quantity should be "1"
    When the user updates the product quantity to "2"
    Then the product quantity should be "2"
    And the product subtotal should be "20.00"

  @regression @positive
  Scenario: Remove product from shopping cart
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    And the user opens the product "Health Book"
    And the user adds the product to the cart
    And the user opens the shopping cart
    When the user removes the product from the cart
    Then the shopping cart should be empty

  @regression @positive
  Scenario: Continue shopping from shopping cart
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    And the user opens the product "Health Book"
    And the user adds the product to the cart
    And the user opens the shopping cart
    When the user clicks continue shopping
    Then the user is on the Demo Web Shop homepage