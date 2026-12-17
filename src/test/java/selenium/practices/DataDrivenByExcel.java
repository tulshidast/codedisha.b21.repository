package selenium.practices;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import utilities.DemoUtil;

public class DataDrivenByExcel {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String pageLoadTimeout = DemoUtil.getValue("pageloadtimeout");

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Long.parseLong(pageLoadTimeout)));
		String implicitWaitTimeout = DemoUtil.getValue("implicitwaittimeout");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(implicitWaitTimeout)));

		driver.get(DemoUtil.getValue("url"));

		ArrayList<Object> data = DemoUtil.readExcelData("urdata", 2);

		driver.findElement(By.xpath("//a[text()='REGISTER']")).click();

		driver.findElement(By.cssSelector("input[name='firstName']")).sendKeys(data.get(0).toString());
		driver.findElement(By.cssSelector("input[name='lastName']")).sendKeys(data.get(1).toString());
		driver.findElement(By.cssSelector("input[name='phone']")).sendKeys(data.get(2).toString());
		WebElement selectDropdown = driver.findElement(By.cssSelector("select[name='country']"));
		DemoUtil.selectOptionFromDropdown(selectDropdown, data.get(3).toString());
	}

}
