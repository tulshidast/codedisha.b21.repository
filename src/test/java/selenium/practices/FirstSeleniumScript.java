package selenium.practices;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FirstSeleniumScript {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		// WebDriver driver = new EdgeDriver();
		// System.setProperty("webdriver.chrome.driver",
		// "C:\\Users\\Admin\\Downloads\\chrome-win64\\chrome-win64\\chrome.exe");
		driver.get("https://www.google.com");

	}

}
