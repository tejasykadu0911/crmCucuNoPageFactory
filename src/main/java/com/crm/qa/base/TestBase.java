package com.crm.qa.base;

import com.crm.qa.util.TestUtil;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class TestBase extends DriverManager {

    public static Properties prop;

//    static WebEventListener listener = new WebEventListener();
//    static WebDriver decoratedDriver = new EventFiringDecorator<>(listener).decorate(driver);

    public TestBase(){
        try{
            prop = new Properties();
            FileInputStream ip = new FileInputStream("/Users/tejaskadu/git/crmCucumberUiAutomation/src/main/java/com/crm/qa/config/config.properties");

            prop.load(ip);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void initialization(){

        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestUtil.PAGE_LOAD_TIMEOUT));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestUtil.IMPLICIT_WAIT));

        driver.get(prop.get("url").toString());
    }

}
