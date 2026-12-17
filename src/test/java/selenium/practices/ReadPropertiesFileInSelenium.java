package selenium.practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utilities.DemoUtil;

public class ReadPropertiesFileInSelenium {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String pageLoadTimeout = DemoUtil.getValue("pageloadtimeout");

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Long.parseLong(pageLoadTimeout)));
		String implicitWaitTimeout = DemoUtil.getValue("implicitwaittimeout");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(implicitWaitTimeout)));

		driver.get(DemoUtil.getValue("url"));

		driver.findElement(By.cssSelector("input[name='userName']")).sendKeys(DemoUtil.getValue("username"));
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys(DemoUtil.getValue("password"));
		driver.findElement(By.cssSelector("input[name='submit']")).click();

	}

}
