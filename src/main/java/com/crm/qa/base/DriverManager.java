package com.crm.qa.base;

import com.crm.qa.util.WebEventListener;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;

import static com.crm.qa.base.TestBase.prop;



public class DriverManager {
    public static WebDriver driver;

    public static WebDriver getDriver() {

        String browserName = prop.get("browser").toString();

        if(browserName.equals("chrome")){
            driver = new ChromeDriver();
        }else if(browserName.equals("firefox")) {
            driver = new FirefoxDriver();
        }

        // Register the listener
        WebEventListener listener = new WebEventListener();
        WebDriver decoratedDriver = new EventFiringDecorator<>(listener).decorate(driver);

        return decoratedDriver;
    }
}
