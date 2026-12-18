Feature: Product Search Functionality

  As a Demo Web Shop customer
  I want to search for products
  So that I can find products available in the store

  @regression @smoke
  Scenario: Search for a valid product - book
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "book"
    Then the search results page should be displayed
    And the search results should contain products

  @regression @smoke
  Scenario: Search for another valid product - computer
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "computer"
    Then the search results page should be displayed
    And the search results should contain products

  @regression @negative
  Scenario: Search for an invalid product
    Given the user is on the Demo Web Shop homepage
    When the user searches for product "xyz123"
    Then the search results page should be displayed
    And no products should be displayed