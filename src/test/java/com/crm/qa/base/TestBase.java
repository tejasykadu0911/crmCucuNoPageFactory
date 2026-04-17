package com.crm.qa.base;

import org.openqa.selenium.WebDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class TestBase {

    public static Properties prop;

    public TestBase() {
        loadProperties();
    }

    // ─── Thread-safe property loading ─────────────────────────────────────
    private static synchronized void loadProperties() {
        if (prop == null) {
            try {
                prop = new Properties();
                FileInputStream ip = new FileInputStream("/Users/tejaskadu/git/crmCucuNopageFactory/src/test/java/com/crm/qa/config/config.properties");
                prop.load(ip);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config.properties", e);
            }
        }
    }

    public static void initialization() {
        // init driver for this thread
        DriverManager.initDriver(prop.getProperty("browser", "chrome"));

        WebDriver driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.get(prop.getProperty("url"));
    }

    // ─── Always fetch from ThreadLocal — never store as field ─────────────
    public static WebDriver getDriver() {
        return DriverManager.getDriver();
    }
}