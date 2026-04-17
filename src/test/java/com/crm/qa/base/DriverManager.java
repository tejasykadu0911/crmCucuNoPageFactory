package com.crm.qa.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {

    // ─── Each thread gets its OWN driver instance ─────────────────────────
    private static final ThreadLocal<WebDriver> threadLocalDriver
            = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return threadLocalDriver.get();
    }

    public static void initDriver(String browser) {
        if (threadLocalDriver.get() == null) {        // don't reinit same thread
            WebDriver driver;

            switch (browser.toLowerCase()) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    options.addArguments("--disable-extensions");
                    // options.addArguments("--headless");   // for CI/CD
                    driver = new ChromeDriver(options);
                    break;

                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Browser not supported: " + browser
                    );
            }

            threadLocalDriver.set(driver);            // bind to current thread
            System.out.println(
                    "Driver started on thread: " + Thread.currentThread().getId()
            );
        }
    }

    public static void quitDriver() {
        if (threadLocalDriver.get() != null) {
            threadLocalDriver.get().quit();
            threadLocalDriver.remove();               // critical — prevent leak
            System.out.println(
                    "Driver quit on thread: " + Thread.currentThread().getId()
            );
        }
    }
}