package com.automation.pages;

import com.automation.driver.DriverManager;
import com.automation.utils.ConfigReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriverWait getWait() {

        int timeout = Integer.parseInt(
                ConfigReader.getProperty("explicit.wait")
        );

        return new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(timeout)
        );
    }

    // Click element after clickable condition
    protected void click(By locator) {

        WebElement element = getWait().until(
                ExpectedConditions.elementToBeClickable(locator)
        );

        element.click();
    }

    // Enter text into input field
    protected void sendKeys(By locator, String value) {

        WebElement element = getWait().until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );

        element.clear();
        element.sendKeys(value);
    }

    // Get element text
    protected String getText(By locator) {

        return getWait().until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    // Check element visibility
    protected boolean isDisplayed(By locator) {

        try {
            return getWait().until(
                    ExpectedConditions.visibilityOfElementLocated(locator)
            ).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    // Get multiple elements
    protected List<WebElement> getElements(By locator) {

        return getWait().until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)
        );
    }

    // Get number of elements
    protected int getElementCount(By locator) {

        return getElements(locator).size();
    }
}