package selenium.practices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAxesMethods {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		// Load a new web page in the current browser window.
		driver.get("https://omayo.blogspot.com/");

		// Maximizes the current window if it is not already maximized
		driver.manage().window().maximize();

		System.out.println(driver.findElement(By.xpath("//button[ends-with(@id,'on9')]")).getText());

	}
}
