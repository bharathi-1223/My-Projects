package Task_02_Hometask_Factory_pattern;

import org.openqa.selenium.WebDriver;

import WebdriverSetUp.Browser;
import WebdriverSetUp.MyChromeDriver;
import factory.BrowserFactory;

public class Task1 {
	WebDriver driver;

	public static void main(String args[]) throws InterruptedException {
		Browser browser = BrowserFactory.getBrowser("chrome");
		browser.intialize();

		WebDriver driver = ((MyChromeDriver) browser).getDriver();
		driver.get("https://demoqa.com/upload-download");
		Thread.sleep(1000);
		driver.manage().window().maximize();

		driver.quit();

	}

}
