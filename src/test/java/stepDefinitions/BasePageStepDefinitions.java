package stepDefinitions;

import org.openqa.selenium.WebDriver;

import hooks.Hooks;

public class BasePageStepDefinitions {

	protected WebDriver driver;
	
	public BasePageStepDefinitions() {
		this.driver = Hooks.driver;
	}
}
