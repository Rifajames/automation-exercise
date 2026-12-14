Feature: Product Search Functionality

  As a user
  I want to search for products
  So that I can find products that I want to purchase

  Background:
    Given I am on the Automation Exercise homepage

  @smoke @products
  Scenario: Search for a product using keyword tshirt

    When I click on the Products menu
    Then the All Products page should be displayed
    And the product list should not be empty

    When I search for product "tshirt"
    Then the Searched Products section should be displayed
    And the search results should contain relevant products for "tshirt"
