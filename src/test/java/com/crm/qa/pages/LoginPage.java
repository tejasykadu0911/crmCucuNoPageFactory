package com.crm.qa.pages;

import com.crm.qa.base.DriverManager;
import com.crm.qa.base.TestBase;
import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.By;

import static org.openqa.selenium.support.PageFactory.initElements;

@Getter
@Setter
public class LoginPage extends TestBase {

    private By loginButton = By.xpath("//span[text()='Log In']");
    private By email = By.xpath("//input[@name='email']");

    private By password = By.xpath("//input[@name='password']");

    private By login = By.xpath("//div[text()='Login']");

    public LoginPage() {
        super();
        // ✅ ThreadLocal driver — safe for parallel
    }

    public void clickLogin(){
        DriverManager.getDriver().findElement(loginButton).click();
    }

    public String getPageTitle(){
        return DriverManager.getDriver().getTitle();
    }

    public HomePage login(String username,String pass) throws InterruptedException {
        DriverManager.getDriver().findElement(email).sendKeys(username);
        DriverManager.getDriver().findElement(password).sendKeys(pass);
        Thread.sleep(3000);
        DriverManager.getDriver().findElement(login).click();
        return new HomePage();
    }


}
