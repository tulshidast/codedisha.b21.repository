package selenium.practices;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorStrategiesInSelenium {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		// Load a new web page in the current browser window.
		driver.get("https://omayo.blogspot.com/");

		// Maximizes the current window if it is not already maximized
		driver.manage().window().maximize();

		// By,name
		WebElement userNameTextField = driver.findElement(By.name("userid"));
		userNameTextField.sendKeys("Welcome to pune");

		// By.className
		WebElement title = driver.findElement(By.className("title"));
		System.out.println("Title of the page = " + title.getText());

		// By.id
		WebElement textField = driver.findElement(By.id("ta1"));
		textField.sendKeys("By id locator strategy");

		// By.tagname
		List<WebElement> buttons = driver.findElements(By.tagName("button"));
		System.out.println("Number of buttons on the webpage = " + buttons.size());

		// By.linktext
		WebElement pageOneLink = driver.findElement(By.linkText("Page One"));
		pageOneLink.click();
		System.out.println("Url after navigating to page one = " + driver.getCurrentUrl());

		// By.partiallinktext
		WebElement partialLinkText = driver.findElement(By.partialLinkText("143.blogspot"));
		partialLinkText.click();
		System.out.println("Url after navigating to 143 blogspot = " + driver.getCurrentUrl());

	}

}
