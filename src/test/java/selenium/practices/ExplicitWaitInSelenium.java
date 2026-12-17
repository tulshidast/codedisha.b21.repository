package selenium.practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitInSelenium {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// webdriver will poll for every 500 milli seconds

		driver.get("https://omayo.blogspot.com/");

		driver.findElement(By.cssSelector("button.dropbtn")).click();

		WebElement facebookLink = driver.findElement(By.xpath("//a[text()='Facebook']"));

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		wait.until(ExpectedConditions.visibilityOf(facebookLink));

		facebookLink.click();

	}

}
