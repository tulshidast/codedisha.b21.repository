package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import core.BasePage;

public class RegistrationPage extends BasePage {

	private final By countryDropdown = By.xpath("//select[@name='country']");

	public List<String> getAllOptionsFromCountryDropdown(WebDriver driver) {
		return utils.DemoUtil.getAllOptionsFromDropdown(driver.findElement(countryDropdown));
	}

}
