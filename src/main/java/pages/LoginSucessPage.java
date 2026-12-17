package pages;

import org.openqa.selenium.By;

import core.BasePage;

public class LoginSucessPage extends BasePage {

	private final By loginSuccessMsg = By.xpath("//h3[text()='Login Successfully']");

	public String getLoginSuccessMsg() {
		return getText(loginSuccessMsg);
	}
}
