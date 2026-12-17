package selenium.practices;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownCommingUnderSelectHtmlTagWithSingleSelection {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://omayo.blogspot.com/");

		WebElement multiSelectDropdown = driver.findElement(By.xpath("//select[@id='drop1']"));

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
		select.selectByContainsVisibleText("oc 4");
		
		Thread.sleep(2000);
		select.selectByIndex(2);
		Thread.sleep(2000);
		select.selectByValue("jkl");
		Thread.sleep(2000);
		// Recommended
		select.selectByVisibleText("doc 1");
		Thread.sleep(2000);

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
		
		System.out.println("#################################################");
		select.deselectByVisibleText("doc 1");

	}

}
