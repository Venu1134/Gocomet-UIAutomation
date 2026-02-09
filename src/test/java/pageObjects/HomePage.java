package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	private By SuccessMessage = By.xpath("//div[contains(text(),'You logged into a secure area!')]");
	
	public boolean verifyUserLoggedIntoSystem() {
		return isDisplayed(SuccessMessage);
	}
}
