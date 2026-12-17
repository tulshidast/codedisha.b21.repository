package selenium.practices;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HowToHandleMultipleWindows {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));

		driver.get("https://omayo.blogspot.com/");

		driver.findElement(By.xpath("//div[@id='footer-3']//a[text()='Blogger']")).click();

		String parentWindowHandle = driver.getWindowHandle();

		Set<String> allWindowsHandles = driver.getWindowHandles();

		for (String windowHandle : allWindowsHandles) {
			if (!(windowHandle.equals(parentWindowHandle))) {
				driver.switchTo().window(windowHandle);
				break;
			}
		}

		driver.findElement(By.xpath("//a[text()='Create your blog' and @class]")).click();

		driver.close();

		driver.switchTo().window(parentWindowHandle);

		driver.findElement(By.cssSelector("#ta1")).sendKeys("Welcome back from child window");

	}

}
