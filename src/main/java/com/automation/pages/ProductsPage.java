package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.automation.driver.DriverManager;

import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage extends BasePage {

    private final By allProductsHeading =
            By.xpath("//h2[normalize-space()='All Products']");

    private final By productCards =
            By.cssSelector(".features_items .product-image-wrapper");

    private final By searchInput =
            By.id("search_product");

    private final By searchButton =
            By.id("submit_search");

    private final By searchedProductsHeading =
            By.xpath("//h2[normalize-space()='Searched Products']");

    private final By productNames =
            By.cssSelector(".features_items .productinfo p");


    public boolean isAllProductsPageDisplayed() {

        System.out.println("Checking All Products heading...");

        System.out.println("Current URL: "
                + DriverManager.getDriver().getCurrentUrl());

        System.out.println("Page title: "
                + DriverManager.getDriver().getTitle());

        return isDisplayed(allProductsHeading);
    }


    public int getProductCount() {

        return getElementCount(productCards);
    }


    public void searchProduct(String productName) {

        sendKeys(searchInput, productName);

        click(searchButton);
    }


    public boolean isSearchedProductsDisplayed() {

        return isDisplayed(searchedProductsHeading);
    }


    public List<String> getProductNames() {

        List<WebElement> elements = getElements(productNames);

        return elements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }


    public boolean hasRelevantSearchResults(String keyword) {

        String normalizedKeyword = normalize(keyword);

        return getProductNames().stream()
                .map(this::normalize)
                .anyMatch(name -> name.contains(normalizedKeyword));
    }


    private String normalize(String value) {

        return value.toLowerCase()
                .replaceAll("[^a-z0-9]", "");
    }
}
