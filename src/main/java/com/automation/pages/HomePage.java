package com.automation.pages;

import com.automation.utils.AdvertisementHandler;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.TimeoutException;

public class HomePage extends BasePage {

    private final By productsMenu =
            By.cssSelector("a[href='/products']");

    public void clickProductsMenu() {

        System.out.println("Clicking Products menu...");

        click(productsMenu);

        AdvertisementHandler.dismissAdvertisement();

        try {
            getWait().until(
                    ExpectedConditions.urlContains("/products")
            );

            System.out.println(
                    "Successfully navigated to Products page."
            );

        } catch (TimeoutException e) {

            throw new AssertionError(
                    "Unable to navigate to Products page. "
                    + "Check whether Google Vignette is blocking navigation.",
                    e
            );
        }
    }
}
