package com.crm.qa;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/Features/",glue = {"com.crm.qa.stepDefs"},
plugin = {"pretty", "html:target/cucumber-reports/report.html"},
        monochrome = true)
//@ConfigurationParameter(key = "cucumber.execution.parallel.enabled", value = "true")
public class TestRunner {
}
