package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	private By Username = By.id("username");
	private By Password = By.id("password");
	private By LoginButton = By.xpath("//i[text()=' Login']");
	private By ErrorMessage = By.xpath("//div[contains(text(),'Your username is invalid!')]");
	
	public void loginUser(String username, String password) {
		type(Username, username);
		type(Password, password);
	}
	
	public void clickOnLoginButton() {
		click(LoginButton);
	}
	
	public boolean errorMessageIsDisplayed() {
		return isDisplayed(ErrorMessage);
	}
}
