package com.automation.hooks;

import com.automation.driver.DriverManager;
import com.automation.utils.ConfigReader;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Hooks {

    @Before
    public void setUp() {
        System.out.println("========== TEST START ==========");

        DriverManager.initializeDriver();

        DriverManager.getDriver().get(
            ConfigReader.getProperty("base.url")
        );
    }

    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = DriverManager.getDriver();

        try {
            if (scenario.isFailed() && driver != null) {

                System.out.println("Test failed. Capturing screenshot...");

                byte[] screenshot =
                    ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

                // Attach screenshot to Cucumber report
                scenario.attach(
                    screenshot,
                    "image/png",
                    scenario.getName()
                );

                // Save screenshot as a physical file
                Path screenshotDirectory =
                    Paths.get("target", "screenshots");

                Files.createDirectories(screenshotDirectory);

                String fileName =
                    scenario.getName()
                    .replaceAll("[^a-zA-Z0-9-_]", "_")
                    + "_"
                    + System.currentTimeMillis()
                    + ".png";

                Path screenshotPath =
                    screenshotDirectory.resolve(fileName);

                Files.write(screenshotPath, screenshot);

                System.out.println(
                    "Screenshot saved: " + screenshotPath
                );
            }

        } catch (Exception e) {

            // Do not hide the original test failure
            System.err.println(
                "Unable to capture screenshot: " + e.getMessage()
            );

        } finally {

            DriverManager.quitDriver();

            System.out.println("========== TEST END ==========");
        }
    }
}