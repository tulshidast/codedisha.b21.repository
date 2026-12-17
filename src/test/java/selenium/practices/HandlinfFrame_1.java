package selenium.practices;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlinfFrame_1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));

		driver.get("https://omayo.blogspot.com/");

		WebElement frame = driver.findElement(By.cssSelector("iframe#navbar-iframe"));
		driver.switchTo().frame(frame);

		WebElement moreDropdown = driver.findElement(By.cssSelector("select[aria-label='More options']"));

		Select select = new Select(moreDropdown);

		select.selectByVisibleText("Share with Facebook");

		String parentWindowHandle = driver.getWindowHandle();

		Set<String> allWindowHandles = driver.getWindowHandles();

		for (String handle : allWindowHandles) {

			if (!(handle.equals(parentWindowHandle))) {
				driver.switchTo().window(handle);
			}

		}

		driver.findElement(By.cssSelector("input#email")).sendKeys("test@gmail.com");

		Thread.sleep(4000);

		driver.close();

		driver.switchTo().window(parentWindowHandle);

		driver.findElement(By.cssSelector("#ta1")).sendKeys("Welcome back");
		
		driver.quit();

	}

}
