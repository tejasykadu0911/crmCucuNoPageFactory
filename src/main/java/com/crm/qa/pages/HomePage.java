package com.crm.qa.pages;

import com.crm.qa.base.DriverManager;
import com.crm.qa.base.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends TestBase {

    private By userNameLabel = By.xpath("//span[@class='user-display' and text()='Tejas kadu']");

    private By contactsLink = By.xpath("//span[@class='item-text' and text()='Contacts']");


    public String getPageTitle(){
        return driver.getTitle();
    }

    public boolean verifyUsernameLabelDisplayed(){
        return driver.findElement(userNameLabel).isDisplayed();
    }

    public void clickOnContacts(){
        driver.findElement(contactsLink).click();
    }

}