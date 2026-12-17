package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FlightsFinderPage;
import pages.HomePage;

public class VerifyTripRadiButton extends BaseTest {

	@Test
	public void verifyDropdownOptions() {
		HomePage homePage = new HomePage();
		FlightsFinderPage flightsFinderPage = new FlightsFinderPage();

		homePage.clickOnFlightsLink();

		// verify radio buttons
		Assert.assertFalse(flightsFinderPage.isOneWayTripRadioButtonSelected(), "One way trip is not selected");
		Assert.assertTrue(flightsFinderPage.isRountTripRadioButtonSelected(), "Round tripis not selected");

	}

}
