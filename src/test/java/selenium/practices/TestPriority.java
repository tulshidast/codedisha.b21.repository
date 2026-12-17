package selenium.practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestPriority {

	WebDriver driver;
	SoftAssert verify;

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/test/newtours/");
		verify = new SoftAssert();
	}

	@Test(priority = 2)
	public void verifyHomePageUrl() {

		verify.assertEquals(driver.getCurrentUrl(), "https://demo.guru99.com/test/newtours/");
		verify.assertAll();

	}

	@Test(priority = 1)
	public void verifyHomeTitle() {

		verify.assertEquals(driver.getTitle(), "Welcome: Mercury Tours");
		verify.assertAll();

	}

	@Test
	public void verifyValidLogin() {

		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin@123");
		driver.findElement(By.xpath("//input[@name='submit']")).click();

		WebElement loginSuccessMsg = driver.findElement(By.xpath("//h3[text()='Login Successfully']"));

		verify.assertEquals(loginSuccessMsg.getText(), "Login Successfully", "User not logged in successfully");

		verify.assertAll();

	}

	@Test(priority = -1)
	public void verifyUserLoggedInOrNot() {

		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin@123");
		driver.findElement(By.xpath("//input[@name='submit']")).click();
		WebElement loginSuccessMsg = driver.findElement(By.xpath("//b[text()=' Thank you for Loggin. ']"));

		verify.assertEquals(loginSuccessMsg.getText(), "Thank you for Loggin.");
		verify.assertAll();

	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
