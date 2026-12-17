package selenium.practices;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNgAnnotaions {

	WebDriver driver;

	@BeforeTest
	public void beforeTest() {
		System.out.println("Before execution of test plan");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("Before execution of class");
	}

	@BeforeMethod
	public void beforeTestCase() {

		System.out.println("Before every test case method");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://omayo.blogspot.com/");
	}

	@Test
	public void verifyHomePageTitle() {
		Assert.assertEquals(driver.getTitle(), "omayo (QAFox.com)");
	}

	@Test
	public void verifyHomePageUrl() {
		Assert.assertEquals(driver.getCurrentUrl(), "https://omayo.blogspot.com/");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("After every test case method");
		if (driver != null) {
			driver.quit();
		}
	}

	@AfterClass
	public void afterClass() {
		System.out.println("After execution of class");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("After execution of test plan");
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("After execution of suite");
	}

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before execution of suite");
	}

}
