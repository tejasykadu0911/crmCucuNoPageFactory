package com.crm.qa.pages;

import com.crm.qa.base.TestBase;
import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.By;

@Getter
@Setter
public class LoginPage extends TestBase {

    private By loginButton = By.xpath("//span[text()='Log In']");
    private By email = By.xpath("//input[@name='email']");

    private By password = By.xpath("//input[@name='password']");

    private By login = By.xpath("//div[text()='Login']");

    public void clickLogin(){
        driver.findElement(loginButton).click();
    }

    public String getPageTitle(){
        return driver.getTitle();
    }

    public HomePage login(String username,String pass) throws InterruptedException {
        driver.findElement(email).sendKeys(username);
        driver.findElement(password).sendKeys(pass);
        Thread.sleep(3000);
        driver.findElement(login).click();
        return new HomePage();
    }


}
