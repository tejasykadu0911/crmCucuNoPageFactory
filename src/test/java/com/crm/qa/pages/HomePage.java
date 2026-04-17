package com.crm.qa.pages;

import com.crm.qa.base.DriverManager;
import com.crm.qa.base.TestBase;
import org.openqa.selenium.By;

public class HomePage extends TestBase {

    private By userNameLabel = By.xpath("//span[@class='user-display' and text()='Tejas kadu']");

    private By contactsLink = By.xpath("//span[@class='item-text' and text()='Contacts']");


    public String getPageTitle(){
        return DriverManager.getDriver().getTitle();
    }

    public boolean verifyUsernameLabelDisplayed(){
        return DriverManager.getDriver().findElement(userNameLabel).isDisplayed();
    }

    public void clickOnContacts(){
        DriverManager.getDriver().findElement(contactsLink).click();
    }

}