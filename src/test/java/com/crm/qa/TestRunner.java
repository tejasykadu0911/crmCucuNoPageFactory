package com.crm.qa;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features  = "src/test/resources/Features/",
        glue      = {"com.crm.qa.stepDefs"},
        plugin    = {
                "pretty",
                "html:target/cucumber-reports/report.html",
                "json:target/cucumber-reports/cucumber.json"
        },
        monochrome = true,
        tags       = "not @ignore"
)
public class TestRunner {
    // empty
}