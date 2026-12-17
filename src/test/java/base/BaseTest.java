package base;

import java.time.Duration;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import core.DriverFactory;
import core.DriverManager;

public class BaseTest {

	@Parameters("browser")
	@BeforeMethod(alwaysRun = true)
	public void setUp(@Optional("chrome") String browser) {

		DriverManager.setDriver(DriverFactory.createDriver(browser));

		DriverManager.getDriver().manage().window().maximize();
		DriverManager.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		DriverManager.getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		DriverManager.getDriver().get(utils.DemoUtil.getValue("url"));

	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverManager.unloadDriver();
	}

}
