package selenium.practices;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import utilities.DemoUtil;

public class VerifyBrokenLinks {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String pageLoadTimeout = DemoUtil.getValue("pageloadtimeout");

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Long.parseLong(pageLoadTimeout)));
		String implicitWaitTimeout = DemoUtil.getValue("implicitwaittimeout");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(implicitWaitTimeout)));

		driver.get(DemoUtil.getValue("url"));

		List<WebElement> links = driver.findElements(By.tagName("a"));

		for (WebElement link : links) {
			String l = link.getAttribute("href");
			verifyLink(l);
		}

	}

	public static void verifyLink(String link) {

		try {
			
			URL url = new URL(link);

			HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();

			httpURLConnection.setConnectTimeout(3000);

			httpURLConnection.connect();

			if (httpURLConnection.getResponseCode() == 200) {
				System.out.println(link + " = " + httpURLConnection.getResponseMessage());
			} else {
				System.out.println(link + " = " + httpURLConnection.getResponseMessage() + "Is broken link");
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
