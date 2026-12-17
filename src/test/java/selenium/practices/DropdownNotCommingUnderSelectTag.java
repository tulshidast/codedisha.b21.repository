package selenium.practices;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropdownNotCommingUnderSelectTag {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://omayo.blogspot.com/");

		selectDropdownOption("Facebook");

		driver.navigate().back();

		selectDropdownOption("Gmail");

		driver.navigate().back();

		selectDropdownOption("Flipkart");

	}

	public static void selectDropdownOption(String optionToBeSelected) throws InterruptedException {

		driver.findElement(By.cssSelector("button.dropbtn")).click();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//div[@id='myDropdown']/a[text()='" + optionToBeSelected + "']")).click();

//		List<WebElement> dropdownOptions = driver.findElements(By.cssSelector("div#myDropdown a"));
//		
//		for (WebElement option : dropdownOptions) {
//			if (option.getText().equalsIgnoreCase(optionToBeSelected)) {
//				option.click();
//				break;
//			}
//		}
	}

}
