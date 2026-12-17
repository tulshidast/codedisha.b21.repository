package selenium.practices;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingInSelenium {

	/*
	 * js.
	 * executeScript("window.scrollTo(document.body.scrollWidth, document.body.scrollHeight)"
	 * );
	 * 
	 * Thread.sleep(2000);
	 * 
	 * WebElement element = driver.findElement(By.cssSelector("input#checkbox2"));
	 * 
	 * js.executeScript("arguments[0].scrollIntoView(true);", element);
	 */

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://omayo.blogspot.com/");

		JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;

		javascriptExecutor.executeScript("window.scrollBy(0, 500)");

		Thread.sleep(2000);

		javascriptExecutor.executeScript("window.scrollBy(0, -300)");

		Thread.sleep(2000);

		javascriptExecutor.executeScript("window.scrollBy(200, 0)");

		Thread.sleep(2000);

		javascriptExecutor.executeScript("window.scrollBy(-200, 0)");

		Thread.sleep(2000);

		javascriptExecutor.executeScript("window.scrollTo(document.body.scrollWidth, document.body.scrollHeight)");

		Thread.sleep(2000);

		WebElement dropdownBtn = driver.findElement(By.xpath("//button[@class='dropbtn']"));

		javascriptExecutor.executeScript("arguments[0].scrollIntoView(true);", dropdownBtn);

		javascriptExecutor.executeScript("arguments[0].click();", dropdownBtn);

	}

}
