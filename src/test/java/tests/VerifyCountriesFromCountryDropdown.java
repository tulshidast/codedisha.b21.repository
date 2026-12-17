package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import core.DriverManager;
import pages.HomePage;
import pages.RegistrationPage;

public class VerifyCountriesFromCountryDropdown extends BaseTest {

	@Test
	public void verifyDropdownOptions() {
		HomePage homePage = new HomePage();
		RegistrationPage registrationPage = new RegistrationPage();

		homePage.clickOnRegistratioLink();
		List<String> actualCountryList = registrationPage.getAllOptionsFromCountryDropdown(DriverManager.getDriver());
		Assert.assertTrue(actualCountryList.contains("INDIA"), "Country is missing");

	}

}
