package selenium.practices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowToHandleFrame {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://omayo.blogspot.com/");

		// By using index of frame
		// driver.switchTo().frame(0);

		// By using id or name attribute of frame
		// driver.switchTo().frame("navbar-iframe");

		// By using webelement (Recommended way to switch on the frame)
		WebElement first_frame = driver.findElement(By.cssSelector("iframe#navbar-iframe"));
		driver.switchTo().frame(first_frame);

		driver.findElement(By.xpath("//td[not(@class)]//input[@name='q']")).sendKeys("Iphone");

		// switch back from frame to main page
		driver.switchTo().defaultContent();

		// driver.switchTo().parentFrame();

		driver.findElement(By.cssSelector("textarea#ta1")).sendKeys("Welcome back to main page");

	}

}
