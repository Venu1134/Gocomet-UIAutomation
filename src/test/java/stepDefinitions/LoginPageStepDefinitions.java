package stepDefinitions;

import org.testng.Assert;

import fcatory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import utils.ConfigReader;

public class LoginPageStepDefinitions extends BasePageStepDefinitions{

	LoginPage loginPage;
	
	@Given("user opens application")
	public void openApplication() {
		driver = DriverFactory.getDriver();
		driver.get(ConfigReader.get("url"));
	}
	
	@When("user enters valid username and password")
	public void enterValidCredentials() {
		
//		String userName = System.getProperty("username");
//		String passWord = System.getProperty("password");
//		
//		if(userName == null || passWord== null) {
//			throw new RuntimeException("Username or Password not provided");
//		}
//		
		loginPage = new LoginPage(driver);
		loginPage.loginUser("tomsmith", "SuperSecretPassword!");
	}
	
	@And("clicks on login button")
	public void clickOnLoginButton() {
		loginPage.clickOnLoginButton();
	}
	
	@When("user enters invalid username and password")
	public void enterInvalidCredentials() {
		loginPage = new LoginPage(driver);
		loginPage.loginUser("venu", "Venu@1134!");
	}
	
	@Then("error message should be displayed")
	public void verifyUserIsLoggedIn() throws Exception {
		Thread.sleep(2000);
		Assert.assertTrue(loginPage.errorMessageIsDisplayed());
	}
}
