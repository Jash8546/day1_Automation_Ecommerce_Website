package com.automationpractice.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Test;

@CucumberOptions(
        features = {"src/test/resources/feature/Login.feature",
                   "src/test/resources/feature/PlaceOrder.feature"},
        glue = "com/automationpractice/steps",
        plugin = {"html:target/cucumber-reports/cucumber.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "json:target/cucumber-reports/cucumber.json"},
        tags = "@smoke"

)

public class RunCukeTest extends AbstractTestNGCucumberTests {

}
