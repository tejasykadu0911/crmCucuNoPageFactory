package com.crm.qa.stepDefs;



import com.crm.qa.base.DriverManager;
import com.crm.qa.base.TestBase;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDefs extends TestBase {
    LoginPage loginPage;
    HomePage homePage;
    public HomePageStepDefs(){
        super();
    }

    @Given("^Login to home page$")
    public void login_page_url_open() throws Throwable {
        initialization();
        loginPage = new LoginPage();
        loginPage.clickLogin();
        System.out.println("loginpageTitle " + loginPage.getPageTitle());
        homePage = loginPage.login( prop.getProperty("username"),prop.getProperty("password"));

        System.out.println("homePage " +homePage.getPageTitle());

        System.out.format("Thread ID homepage .", Thread.currentThread().getId());

    }

    @When("^verify usernamelabel$")
    public void usernamelabel() throws Throwable {
        homePage.verifyUsernameLabelDisplayed();
    }


    @And("^click on contacts$")
    public void clickOncontacts() throws Throwable {
        homePage.clickOnContacts();
    }


    @Then("^close home application$")
    public void closeApp() throws Throwable {
        DriverManager.getDriver().close();
    }

}
