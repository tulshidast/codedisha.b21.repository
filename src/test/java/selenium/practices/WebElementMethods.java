package selenium.practices;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {

	public static void main(String[] args) throws InterruptedException, IOException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://omayo.blogspot.com/");

		WebElement textArea = driver.findElement(By.xpath("//textarea[@id='ta1']"));

		// Use this method to simulate typing into an element, which may set its value.
		textArea.sendKeys("Welcome to codedisha");

		Thread.sleep(2000);

		textArea.clear();

		Thread.sleep(2000);

		textArea.sendKeys("Welcome back to codedisha");

		// Get the value of the given attribute of the element.
		String colsAttributeValue = textArea.getAttribute("cols");
		System.out.println("Cols attribute value = " + colsAttributeValue);

		String rowsAttributeValue = textArea.getAttribute("rows");
		System.out.println("Rows attribute value = " + rowsAttributeValue);

		// Where on the page is the top left-hand corner of the rendered element?
		Point point = textArea.getLocation();
		int x = point.getX();
		int y = point.getY();

		System.out.println("X axis value = " + x + "\n" + "Y axis value = " + y);

		// The location and size of the rendered element
		Rectangle rectangle = textArea.getRect();
		int h = rectangle.getHeight();
		int w = rectangle.getWidth();

		System.out.println("Height of element = " + h + "\n" + "Width of element = " + w);

		// Capture the screenshot and store it in the specified location.
		File textAreaScreenShot = textArea.getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(textAreaScreenShot,
				new File("src/test/resources/screenshots/" + System.currentTimeMillis() + "_test.png"));

		// What is the width and height of the rendered element?
		Dimension dimension = textArea.getSize();
		h = dimension.getHeight();
		w = dimension.getWidth();
		System.out.println("Height of element = " + h + "\n" + "Width of element = " + w);

		// Get the tag name of this element.
		String tagNameOFWebElement = textArea.getTagName();
		System.out.println("Tag name of element = " + tagNameOFWebElement);

		WebElement delayedText = driver.findElement(By.cssSelector("#delayedText"));

		System.out.println("Is textArea displyed = " + textArea.isDisplayed());

		// Is this element displayed or not
		System.out.println("Is text displyed = " + delayedText.isDisplayed());

		Thread.sleep(6000);

		System.out.println("Is text displyed = " + delayedText.isDisplayed());

		WebElement button1 = driver.findElement(By.cssSelector("#but1"));
		WebElement button2 = driver.findElement(By.cssSelector("#but2"));

		System.out.println("Is button1 enabled = " + button1.isEnabled());
		System.out.println("Is button2 enabled = " + button2.isEnabled());

		// Get the visible (i.e. not hidden by CSS) text of this element
		System.out.println("Text of button 2 = " + button2.getText());

		WebElement bikeRadioButton = driver.findElement(By.cssSelector("input[value='Bike']"));
		WebElement bicycleRadioButton = driver.findElement(By.cssSelector("input[value='Bicycle']"));
		WebElement penCheckBox = driver.findElement(By.cssSelector("input[value='Pen']"));
		WebElement bookCheckBox = driver.findElement(By.cssSelector("input[value='Book']"));

		// Determine whether this element is selected or not
		System.out.println("Is bike radio button selected = " + bikeRadioButton.isSelected());
		System.out.println("Is bicycle radio button selected = " + bicycleRadioButton.isSelected());

		System.out.println("Is pen check box is checked = " + penCheckBox.isSelected());
		System.out.println("Is book check box is checked = " + bookCheckBox.isSelected());

		// Click this element
		bikeRadioButton.click();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input[value='Laptop']")).click();

		WebElement dropdown = driver.findElement(By.xpath("//button[@class='dropbtn']"));

		// Get the value of a given CSS property.
		String cssValue = dropdown.getCssValue("background-color");
		System.out.println("Background-color = " + cssValue);

	}

}
