package com.crm.qa.stepDefs;


import com.crm.qa.base.DriverManager;
import com.crm.qa.base.TestBase;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class loginPageStepDefs extends TestBase {

    LoginPage loginPage;
    HomePage homePage;
    public loginPageStepDefs(){
        super();
    }

    @Given("^Login page url$")
    public void login_page_url_open() throws Throwable {
        initialization();
        System.out.format("Thread ID login .", Thread.currentThread().getId());

    }

    @When("^login to page$")
    public void login_page() throws Throwable {
        loginPage = new LoginPage();
        loginPage.clickLogin();
        System.out.println(loginPage.getPageTitle());
        homePage = loginPage.login( prop.getProperty("username"),prop.getProperty("password"));

        System.out.println("loginPage.validateLoginPageTitle()");
    }


    @Then("^close application$")
    public void closeApp() {
        DriverManager.getDriver().close();
    }

}
