package selenium.practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait_2 {

	public static void main(String args[]) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");

		WebElement delayedText = driver.findElement(By.cssSelector("#delayedText"));

		System.out.println("Is delayed text visible before explicit wait = " + delayedText.isDisplayed());

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		wait.until(ExpectedConditions.visibilityOf(delayedText));

		System.out.println("Is delayed text visible after explicit wait = " + delayedText.isDisplayed());

		WebElement dissapperText = driver.findElement(By.cssSelector("#deletesuccess"));

		System.out.println("Is dissapper text visible before explicit wait = " + dissapperText.isDisplayed());

		wait.until(ExpectedConditions.invisibilityOf(dissapperText));

		System.out.println("Is dissapper text visible after explicit wait = " + dissapperText.isDisplayed());

	}

}
