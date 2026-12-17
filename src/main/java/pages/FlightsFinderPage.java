package pages;

import org.openqa.selenium.By;

import core.BasePage;

public class FlightsFinderPage extends BasePage {

	private final By roundTripRadioBtn = By.xpath("//input[@value='roundtrip']");
	private final By oneWayTripRadioBtn = By.xpath("//input[@value='oneway']");

	public boolean isRountTripRadioButtonSelected() {
		return isElementSelected(roundTripRadioBtn);
	}

	public boolean isOneWayTripRadioButtonSelected() {
		return isElementSelected(oneWayTripRadioBtn);
	}

}
