package core;

import org.openqa.selenium.WebDriver;

public final class DriverManager {

	private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<WebDriver>();

	private DriverManager() {

	}

	public static WebDriver getDriver() {
		return DRIVER.get();
	}

	public static void setDriver(WebDriver driver) {
		DRIVER.set(driver);
	}

	public static void unloadDriver() {
		WebDriver driver = DRIVER.get();
		try {
			if (driver != null) {
				driver.quit();
			}
		} finally {
			DRIVER.remove();
		}
	}

}
