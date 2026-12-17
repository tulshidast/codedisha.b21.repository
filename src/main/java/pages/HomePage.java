package pages;

import org.openqa.selenium.By;

import core.BasePage;

public class HomePage extends BasePage {

	private final By username = By.xpath("//input[@name='userName']");
	private final By password = By.xpath("//input[@name='password']");
	private final By submit = By.xpath("//input[@name='submit']");
	private final By registerLink = By.xpath("//a[text()='REGISTER']");
	private final By flightsLink = By.linkText("Flights");

	public void doLogin(String uName, String pass) {
		enterText(username, uName);
		enterText(password, pass);
		click(submit);
	}

	public void enterUserName(String userName) {
		enterText(username, userName);
	}

	public void clickOnRegistratioLink() {
		click(registerLink);
	}

	public void clickOnFlightsLink() {
		click(flightsLink);
	}

}
