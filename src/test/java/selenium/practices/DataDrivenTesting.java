package selenium.practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenTesting {

	WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/test/newtours/");
	}

	@Test(dataProvider = "userKaData", enabled = true)
	public void verifyValidUserLogin(String uname, String pass, String loginMsg) {
		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pass);
		driver.findElement(By.xpath("//input[@name='submit']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//h3[text()='Login Successfully']")).getText(), loginMsg);
	}

	@DataProvider(name = "userKaData")
	public String[][] dataProvider() {
		String uData[][] = { { "Admin", "Admin@123", "Login Successfully" },
				{ "user", "user@123", "Login Successfully" }, { "user1", "user@123", "Login Successfully" } };
		return uData;
	}

	@Test(dataProvider = "userKaData2", enabled = false)
	public void verifyInValidUserLogin(String uname, String pass, String loginMsg) {
		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pass);
		driver.findElement(By.xpath("//input[@name='submit']")).click();
		Assert.assertEquals(
				driver.findElement(By.xpath("//span[normalize-space()='Enter your userName and password correct']"))
						.getText().trim(),
				loginMsg);
	}

	@DataProvider(name = "userKaData2")
	public String[][] dataProvider_1() {
		String uData[][] = { { "xsdfrsd", "fddfff", "Enter your userName and password correct" },
				{ "fdddf", "12333@123", "Enter your userName and password correct" },
				{ "ug#$$", "user@123#$$##", "Enter your userName and password correct" } };
		return uData;
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
