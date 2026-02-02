package WebDriverCaseStudy;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MultipleDrivers_CaseStudy {
	WebDriver driver;
	List<String> urls = Arrays.asList("https://opensource-demo.orangehrmlive.com",
			"https://demo.opencart.com/",
			"https://www.bing.com/",
			"https://www.hollandandbarrett.com/", 
			"http://www.amazon.com/");

	@Test(priority = 2)
	public void ChromeBrowserTest() {
		System.out.println("***Google Chrome Browser Test***");
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		for (String urlToOpen : urls) {
			driver.get(urlToOpen);

			String actualTitle = driver.getTitle();
			String url = driver.getCurrentUrl();
			int length = url.length();

			System.out.println("Opened URL: " + urlToOpen);
			System.out.println("Current Title: " + actualTitle);
			System.out.println("Current URL: " + url);
			System.out.println("Current URL length: " + length);

			if (actualTitle != null && !actualTitle.trim().isEmpty()) {
				System.out.println("Title is present: Test script passed.....");
			} else {
				System.out.println("Title is empty: Test Script Failed");
			}

			String beforeRefresh = driver.getCurrentUrl();
			driver.navigate().refresh();
			String afterRefresh = driver.getCurrentUrl();

			if (beforeRefresh.equals(afterRefresh)) {
				System.out.println("URL matched after refresh: Test script passed.....");
			} else {
				System.out.println("URL changed after refresh: Test Script Failed");
			}

			System.out.println("---------------------------------------------------------");
		}

		driver.quit();
		System.out.println("=========================================================");
	}

	@Test(priority = 1)
	public void FirefoxBrowserTest() {
		System.out.println("***Firefox Browser Test***");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();

		for (String urlToOpen : urls) {
			driver.get(urlToOpen);

			String actualTitle = driver.getTitle();
			String url = driver.getCurrentUrl();
			int length = url.length();

			System.out.println("Opened URL: " + urlToOpen);
			System.out.println("Current Title: " + actualTitle);
			System.out.println("Current URL: " + url);
			System.out.println("Current URL length: " + length);

			if (actualTitle != null && !actualTitle.trim().isEmpty()) {
				System.out.println("Title is present: Test script passed.....");
			} else {
				System.out.println("Title is empty: Test script failed.....");
			}

			String beforeRefresh = driver.getCurrentUrl();
			driver.navigate().refresh();
			String afterRefresh = driver.getCurrentUrl();

			if (beforeRefresh.equals(afterRefresh)) {
				System.out.println("URL matched after refresh: Test script passed.....");
			} else {
				System.out.println("URL changed after refresh: Test Script Failed");
			}

			System.out.println("---------------------------------------------------------");
		}

		driver.quit();
		System.out.println("=========================================================");
	}

	@Test(priority = 0)
	public void EdgeBrowserTest() {
		System.out.println("***Microsoft Edge Browser Test***");
		driver = new EdgeDriver();
		driver.manage().window().maximize();

		for (String urlToOpen : urls) {
			driver.get(urlToOpen);

			String actualTitle = driver.getTitle();
			String url = driver.getCurrentUrl();
			int length = url.length();

			System.out.println("Opened URL: " + urlToOpen);
			System.out.println("Current Title: " + actualTitle);
			System.out.println("Current URL: " + url);
			System.out.println("Current URL length: " + length);

			if (actualTitle != null && !actualTitle.trim().isEmpty()) {
				System.out.println("Title is present: Test script passed.....");
			} else {
				System.out.println("Title is empty: Test script failed.....");
			}

			String beforeRefresh = driver.getCurrentUrl();
			driver.navigate().refresh();
			String afterRefresh = driver.getCurrentUrl();

			if (beforeRefresh.equals(afterRefresh)) {
				System.out.println("URL matched after refresh: Test script passed.....");
			} else {
				System.out.println("URL changed after refresh: Test Script Failed");
			}

			System.out.println("---------------------------------------------------------");
		}

		driver.quit();
		System.out.println("=========================================================");
	}

}
