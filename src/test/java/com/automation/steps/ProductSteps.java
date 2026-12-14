package com.automation.steps;

import com.automation.pages.HomePage;
import com.automation.pages.ProductsPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.junit.jupiter.api.Assertions;

public class ProductSteps {

    private final HomePage homePage;
    private final ProductsPage productsPage;

    public ProductSteps() {
        this.homePage = new HomePage();
        this.productsPage = new ProductsPage();
    }


    @Given("I am on the Automation Exercise homepage")
    public void iAmOnTheHomepage() {

        Assertions.assertTrue(
                com.automation.driver.DriverManager
                        .getDriver()
                        .getCurrentUrl()
                        .contains("automationexercise.com"),
                "Homepage URL is incorrect"
        );
    }


    @When("I click on the Products menu")
    public void iClickOnProductsMenu() {

        homePage.clickProductsMenu();
    }


    @Then("the All Products page should be displayed")
    public void allProductsPageShouldBeDisplayed() {

        Assertions.assertTrue(
                productsPage.isAllProductsPageDisplayed(),
                "All Products heading is not displayed"
        );
    }


    @Then("the product list should not be empty")
    public void productListShouldNotBeEmpty() {

        int productCount = productsPage.getProductCount();

        Assertions.assertTrue(
                productCount > 0,
                "Product list is empty"
        );

        System.out.println(
                "Total products displayed: " + productCount
        );
    }


    @When("I search for product {string}")
    public void iSearchForProduct(String productName) {

        productsPage.searchProduct(productName);
    }


    @Then("the Searched Products section should be displayed")
    public void searchedProductsShouldBeDisplayed() {

        Assertions.assertTrue(
                productsPage.isSearchedProductsDisplayed(),
                "Searched Products heading is not displayed"
        );
    }


    @Then("the search results should contain relevant products for {string}")
    public void searchResultsShouldContainRelevantProducts(
            String keyword) {

        Assertions.assertTrue(
                productsPage.hasRelevantSearchResults(keyword),
                "No relevant products found for: " + keyword
        );

        System.out.println(
                "Relevant products found for: " + keyword
        );
    }
}
