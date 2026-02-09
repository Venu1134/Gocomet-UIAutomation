package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import pageObjects.HomePage;

public class HomePageStepDefinitions extends BasePageStepDefinitions{

	HomePage homePage;
	
	@Then("user should be on homepage")
	public void verifyUserIsLoggedIn() {
		homePage = new HomePage(driver);
		Assert.assertTrue(homePage.verifyUserLoggedIntoSystem());
	}
}
