package selenium.practices;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownCommingUnderSelectHtmlTag {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://omayo.blogspot.com/");

		WebElement multiSelectDropdown = driver.findElement(By.xpath("//select[@id='multiselect1']"));

		Select select = new Select(multiSelectDropdown);

		// Whether this select element support selecting multiple options at the same
		// time
		boolean isMultipleSelection = select.isMultiple();
		System.out.println("Is multi selection allowed = " + isMultipleSelection);
		System.out.println("#################################################");
		// All options belonging to this select tag
		List<WebElement> allOptionsFromDropdown = select.getOptions();

		for (WebElement option : allOptionsFromDropdown) {
			System.out.println("Option = " + option.getText());
		}

		System.out.println("#################################################");
		// methods to select value(s) from dropdown
		select.selectByContainsVisibleText("Hyu");

		select.selectByIndex(3);
		select.selectByValue("swiftx");
		// Recommended
		select.selectByVisibleText("Volvo");

		System.out.println("#################################################");
		// The first selected option
		WebElement firstSelectedOption = select.getFirstSelectedOption();
		System.out.println("First selected option = " + firstSelectedOption.getText());

		// All selected options belonging to this select tag
		System.out.println("#################################################");
		List<WebElement> allSelectedOption = select.getAllSelectedOptions();

		for (WebElement option : allSelectedOption) {
			System.out.println("Option = " + option.getText());
		}

		// methods to deselect value(s) from dropdown
		select.deSelectByContainsVisibleText("Hyu");
		select.deselectByIndex(3);
		select.deselectByValue("swiftx");
		// Recommended
		select.deselectByVisibleText("Volvo");

		Thread.sleep(2000);

		select.selectByContainsVisibleText("Hyu");
		select.selectByIndex(3);
		select.selectByValue("swiftx");
		// Recommended
		select.selectByVisibleText("Volvo");

		Thread.sleep(2000);
		select.deselectAll();

	}

}
