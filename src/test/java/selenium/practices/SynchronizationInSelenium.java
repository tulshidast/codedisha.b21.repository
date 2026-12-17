package selenium.practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SynchronizationInSelenium {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		// webdriver will poll for every 500 milli seconds

		driver.get("https://omayo.blogspot.com/");

		WebElement link = driver.findElement(By.xpath("//a[@id='sachin']"));
	}

}
