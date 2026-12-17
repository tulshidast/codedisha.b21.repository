package selenium.practices;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AdvanceActionsInSelenium {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");

		Actions actions = new Actions(driver);

		WebElement googleApps = driver.findElement(By.cssSelector("a[aria-label='Google apps']"));

		// actions.moveToElement(googleApps).build().perform();

		// actions.contextClick(googleApps).build().perform();

		WebElement gmailAppLogo = driver.findElement(By.cssSelector("a[aria-label='Gmail ']"));

		// actions.doubleClick(gmailAppLogo).build().perform();

		WebElement searchTextField = driver.findElement(By.cssSelector("textarea[name='q']"));

		actions.click(searchTextField).keyDown(searchTextField, Keys.SHIFT).keyDown(searchTextField, "a")
				.keyUp(searchTextField, Keys.SHIFT).keyUp(searchTextField, "a").build().perform();

		driver.navigate().to("https://omayo.blogspot.com/");

		WebElement textAreaFieldTwo = driver.findElement(By.xpath("//textarea[@cols='30']"));

		WebElement textAreaField = driver.findElement(By.xpath("//textarea[@id='ta1']"));

		actions.click(textAreaFieldTwo).keyDown(textAreaFieldTwo, Keys.CONTROL).keyDown(textAreaFieldTwo, "a")
				.keyUp(textAreaFieldTwo, "a").keyDown(textAreaFieldTwo, "x").keyUp(textAreaFieldTwo, Keys.CONTROL)
				.keyUp(textAreaFieldTwo, "x").click(textAreaField).keyDown(textAreaField, Keys.CONTROL)
				.keyDown(textAreaField, "v").keyUp(textAreaField, Keys.CONTROL).keyUp(textAreaField, "v").build()
				.perform();

		actions.scrollToElement(driver.findElement(By.cssSelector("button.dropbtn"))).build().perform();

		driver.navigate().to("https://jqueryui.com/droppable/");

		driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));

		WebElement source = driver.findElement(By.cssSelector("#draggable"));
		WebElement target = driver.findElement(By.cssSelector("#droppable"));

		actions.dragAndDrop(source, target).build().perform();

		actions.scrollByAmount(0, 500).build().perform();
	}

}
