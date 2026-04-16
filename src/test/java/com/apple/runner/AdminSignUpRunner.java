package com.apple.runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features/AdminSignUp.feature",
    glue = "com.apple.stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-report.html"
    },
    monochrome = true
)
public class AdminSignUpRunner extends AbstractTestNGCucumberTests {
}

