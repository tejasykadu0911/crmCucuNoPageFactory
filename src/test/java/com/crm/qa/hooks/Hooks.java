package com.crm.qa.hooks;

import com.crm.qa.base.DriverManager;
import com.crm.qa.base.TestBase;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks extends TestBase {

    public Hooks() {
        super();
    }

    @Before(order = 0)                              // runs first
    public void setUp(Scenario scenario) {
        System.out.println(
                "▶ Scenario: " + scenario.getName() +
                        " | Thread: "  + Thread.currentThread().getId()
        );
        initialization();                   // new driver per thread
    }

    @After(order = 0)                               // runs last
    public void tearDown(Scenario scenario) {
        if (DriverManager.getDriver() != null) {

            // ─── Screenshot on failure ─────────────────────────────
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(
                        screenshot,
                        "image/png",
                        "FAILED: " + scenario.getName()
                );
            }

            DriverManager.quitDriver();              // quit this thread's driver
        }
    }
}