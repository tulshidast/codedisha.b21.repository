package selenium.practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestNgParameters {

	WebDriver driver;
	SoftAssert verify;

	@BeforeMethod(alwaysRun = true)
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/test/newtours/");
		verify = new SoftAssert();
	}

	@Test(groups = { "param" })
	@Parameters({ "username", "password" })
	public void verifyValidLogin(@Optional("user1") String username, @Optional("user@123") String password) {

		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys(username);
		Reporter.log("Before entering password");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
		Reporter.log("After entering password");
		Reporter.log("Before clicking submit button");
		driver.findElement(By.xpath("//input[@name='submit']")).click();
		Reporter.log("After clicking submit button");

		WebElement loginSuccessMsg = driver.findElement(By.xpath("//h3[text()='Login Successfully']"));

		verify.assertEquals(loginSuccessMsg.getText(), "Login Successfully", "User not logged in successfully");

		verify.assertAll();

	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}

}
