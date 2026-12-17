package selenium.practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNgHardAssert {

	WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/test/newtours/");
	}

	@Test
	public void verifyValidUserLogin() {
		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin@123");
		driver.findElement(By.xpath("//input[@name='submit']")).click();

		WebElement loginSuccessMsg = driver.findElement(By.xpath("//h3[text()='Login Successfully']"));

		WebElement thankYouForLoginMsg = driver.findElement(By.xpath("//b[text()=' Thank you for Loggin. ']"));

		Assert.assertEquals(loginSuccessMsg.getText(), "Login Successfully");
		Assert.assertEquals(loginSuccessMsg.getText(), "Login Successfully", "User not logged in successfully");

		Assert.assertTrue(thankYouForLoginMsg.getText().equals("Thank you for Loggin."));
		Assert.assertTrue(thankYouForLoginMsg.getText().equals("Thank you for Loggin."),
				"User not logged in successfully");

		Assert.assertNotEquals(loginSuccessMsg.getText(), "Login Successfully ");
		Assert.assertNotEquals(loginSuccessMsg.getText(), "Login Successfully ", "User not logged in successfully");

		Assert.assertFalse(thankYouForLoginMsg.getText().equals("Thank you for Loggin. "));
		
		Assert.assertFalse(thankYouForLoginMsg.getText().equals("Thank you for Loggin."),
				"User not logged in successfully");
		
		System.out.println("After assertion failure");

	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
