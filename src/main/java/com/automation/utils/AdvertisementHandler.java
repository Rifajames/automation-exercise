package com.automation.utils;

import com.automation.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AdvertisementHandler {

    private static final By DISMISS_BUTTON =
            By.id("dismiss-button");

    public static boolean dismissAdvertisement() {

        WebDriver driver = DriverManager.getDriver();

        System.out.println("Checking Google Vignette...");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(8));

        try {
            return wait.until(d -> {

                d.switchTo().defaultContent();

                List<WebElement> frames =
                        d.findElements(By.tagName("iframe"));

                for (int i = 0; i < frames.size(); i++) {

                    try {
                        d.switchTo().defaultContent();

                        List<WebElement> currentFrames =
                                d.findElements(By.tagName("iframe"));

                        if (i >= currentFrames.size()) {
                            continue;
                        }

                        d.switchTo().frame(currentFrames.get(i));

                        List<WebElement> buttons =
                                d.findElements(DISMISS_BUTTON);

                        if (!buttons.isEmpty()
                                && buttons.get(0).isDisplayed()
                                && buttons.get(0).isEnabled()) {

                            buttons.get(0).click();

                            System.out.println(
                                    "Advertisement dismissed in iframe "
                                            + i
                            );

                            d.switchTo().defaultContent();

                            return true;
                        }

                    } catch (
                            NoSuchElementException |
                            StaleElementReferenceException e
                    ) {
                        // Continue checking other iframes.
                    }
                }

                d.switchTo().defaultContent();

                return false;
            });

        } catch (TimeoutException e) {

            driver.switchTo().defaultContent();

            System.out.println(
                    "No dismiss button found. Continue checking navigation."
            );

            return false;
        }
    }
}
