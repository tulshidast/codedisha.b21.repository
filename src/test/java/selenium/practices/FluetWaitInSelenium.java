package selenium.practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class FluetWaitInSelenium {

	public static void main(String args[]) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));

		WebElement delayedText = driver.findElement(By.cssSelector("#delayedText"));

		System.out.println("Is delayed text visible before explicit wait = " + delayedText.isDisplayed());

		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(25))
				.pollingEvery(Duration.ofMillis(10)).ignoring(Exception.class);

		wait.until(ExpectedConditions.visibilityOf(delayedText));

		System.out.println("Is delayed text visible after explicit wait = " + delayedText.isDisplayed());

		WebElement dissapperText = driver.findElement(By.cssSelector("#deletesuccess"));

		System.out.println("Is dissapper text visible before explicit wait = " + dissapperText.isDisplayed());

		wait.until(ExpectedConditions.invisibilityOf(dissapperText));

		System.out.println("Is dissapper text visible after explicit wait = " + dissapperText.isDisplayed());

	}

}
