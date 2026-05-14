package com.demoblaze.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestRunner - Runs all Cucumber BDD tests
 * Author: Parul Tiwari
 *
 * How to run specific tags:
 * @smoke    = smoke tests only
 * @login    = login tests only
 * @cart     = cart tests only
 * @home     = home page tests only
 * @negative = negative tests only
 * @checkout = checkout tests only
 */
@CucumberOptions(
    features = "src/test/resources/features",
    glue     = {
        "com.demoblaze.stepDefinitions",
        "com.demoblaze.hooks"
    },
    tags     = "not @ignore",
    plugin   = {
        "pretty",
        "html:reports/demoblaze-report.html",
        "json:reports/demoblaze-report.json"
    },
    monochrome = true
)
public class TestRunner 
    extends AbstractTestNGCucumberTests {
}
