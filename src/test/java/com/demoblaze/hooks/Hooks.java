package com.demoblaze.hooks;

import com.demoblaze.utils.ConfigReader;
import com.demoblaze.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Hooks - Before and After each scenario
 * Author: Parul Tiwari
 */
public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("==========================");
        System.out.println("Starting: " 
            + scenario.getName());
        System.out.println("Tags: " 
            + scenario.getSourceTagNames());
        System.out.println("==========================");

        String browser = ConfigReader.getBrowser();
        DriverManager.initDriver(browser);
    }

    @After
    public void tearDown(Scenario scenario) {

        // Take screenshot if test FAILED
        if (scenario.isFailed()) {
            System.out.println("FAILED: " 
                + scenario.getName());
            try {
                byte[] screenshot = 
                    ((TakesScreenshot) 
                    DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot,
                    "image/png", 
                    "Failure Screenshot");
            } catch (Exception e) {
                System.out.println(
                    "Screenshot failed: " 
                    + e.getMessage());
            }
        }

        System.out.println("Status: " 
            + scenario.getStatus());
        DriverManager.quitDriver();
    }
}
