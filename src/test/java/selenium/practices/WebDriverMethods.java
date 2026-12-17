package selenium.practices;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		// Load a new web page in the current browser window.
		driver.get("https://omayo.blogspot.com/");

		// Maximizes the current window if it is not already maximized
		driver.manage().window().maximize();

		WebElement textAreaField = driver.findElement(By.xpath("//textarea[@id='ta1']"));
		textAreaField.sendKeys("Welcome to pune");

		List<WebElement> radioButton = driver.findElements(By.xpath("//input[@type='radio']"));

		for (WebElement rbutton : radioButton) {
			System.out.println(rbutton.getAttribute("value"));
		}

		// Get a string representing the current URL that the browser is looking at.
		String currentUrl = driver.getCurrentUrl();
		System.out.println("Current loaded url = " + currentUrl);

		// Get the source of the last loaded page.
		String htmlSourceCode = driver.getPageSource();
		// System.out.println(htmlSourceCode);

		// Get the title of the current page.
		String pageTitle = driver.getTitle();
		System.out.println("Page title = " + pageTitle);

		// Load a new web page in the current browser window.
		driver.navigate().to("https://www.amazon.in/");

		// Move back a single "item" in the browser's history.
		Thread.sleep(2000);
		driver.navigate().back();

		// Move a single "item" forward in the browser's history.
		Thread.sleep(2000);
		driver.navigate().forward();

		// Refresh the current page
		Thread.sleep(2000);
		driver.navigate().refresh();

		// Return an opaque handle to this window that uniquely identifies it within
		// this driver instance. This can be used to switch to this window at a later
		// date
		String currentlyFocusWindowHandle = driver.getWindowHandle();

		System.out.println("Current focus window = " + currentlyFocusWindowHandle);

		driver.switchTo().newWindow(WindowType.WINDOW).get("https://www.flipkart.com/");

		Set<String> allWindowsHandle = driver.getWindowHandles();

		for (String handle : allWindowsHandle) {

			System.out.println(handle);

		}

		// Close the current window, quitting the browser if it's the last window
		// currently open.
		// driver.close();

		driver.quit();

	}

}
