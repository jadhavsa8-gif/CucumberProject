package stepDefinations;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import PageObjects.AccountRegestrationPage;
import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Steps extends BaseClass {
	

	@Given("User Launch Chrome browser")
    public void user_launch_chrome_browser() 
	{
		lp= new LoginPage(driver);
		hp = new HomePage(driver);
	    MAP = new MyAccountPage(driver);
	    regPage = new AccountRegestrationPage(driver);
	

    }
	
    @When("User opens URL {string}")
    public void user_opens_url(String url) 
    {
    	logger.info("***** launching browser *****");
    	driver.get(url);
    }
    
    @And("User click on My Account link")
    public void user_click_on_my_account_link() {
    	logger.info("***** click on my account link *****");
    	hp.clickMyAcount();
    	
    }
    
    @And("User click on Login link")
    public void user_click_on_login_link() {
    	logger.info("***** click on login link *****");
        hp.clickLogin();
    }
    
    @And("User enters Email as {string} and Password {string}")
    public void user_enters_email_and_password(String email, String password) 
    {
    	logger.info("***** Enter Email and password *****");
    	lp.setEmail(email);
    	lp.setPassword(password);
  
    }
    @And("Click on Login button")
    public void click_on_login_button() throws InterruptedException {
    	logger.info("***** click on login button *****");
        lp.clickLogin();
        Thread.sleep(4000);
    }
    
    @Then("Page Title should be {string}")
    public void page_title_should_be(String expectedTitle) 
    {
    	logger.info("***** Varify page title *****");
    	 String actualTitle = driver.getTitle();
         Assert.assertEquals(expectedTitle, actualTitle);

    }
    
    @When("User click on Log out Link")
    public void user_click_on_logout_link() throws InterruptedException {
      	logger.info("***** click on log out link *****");
    	MAP.clickLogout();
    	Thread.sleep(2000);
  
    }

    
    //Regester Account Step definations....
    
    @And("User click on Register link")
    public void user_click_on_register_link() {
    	logger.info("***** click on Register link *****");
        hp.clickRegester();
    }
    
    
    
    @When("User enters Personal Details")
    public void user_enters_personal_details() {
    	logger.info("***** enter personal details *****");

		regPage.setFirstName(randomString().toUpperCase());
		regPage.setLastName(randomString().toUpperCase());
		regPage.setEmail(randomString()+"@gmail.com");
		regPage.setTelphone(randomNumber());
		
		String password = randomAlphaNumeric();
		regPage.setPassword(password);
		regPage.setConfirmPassword(password);
		regPage.setPrivacyPolicy();
    }
    
    @And("click on Continue button")
    public void click_on_continue_button() {
    	logger.info("***** click on continue button *****");
        regPage.clickContinue();
    }
    
    @Then("User can view confirmation message {string}")
    public void user_can_view_confirmation_message(String expectedMsg) {
    	logger.info("***** Verify confirmation messagess *****");
        String actualMsg = regPage.getConfirmationMsg();
        Assert.assertEquals(expectedMsg, actualMsg);
    }
    
    
 
}
