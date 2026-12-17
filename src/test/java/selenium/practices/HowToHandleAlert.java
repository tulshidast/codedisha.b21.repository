package selenium.practices;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HowToHandleAlert {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://omayo.blogspot.com/");

		// driver.findElement(By.cssSelector("input#alert1")).click();

		driver.findElement(By.cssSelector("#prompt")).click();

		Thread.sleep(2000);

		Alert alt = driver.switchTo().alert();

		String msg = alt.getText();
		System.out.println("Alert msg = " + msg);

		alt.sendKeys("Welcome to alert");

		// alt.accept();

		alt.dismiss();

		driver.findElement(By.cssSelector("#ta1")).sendKeys("Welcome back to text field");

	}

}
