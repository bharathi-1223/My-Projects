package webdriverSetUp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverSetUp {
	
	public WebDriver driver;
	
	public WebDriverSetUp()
	{
		//set up webdriver
		WebDriverManager.chromedriver().setup();
		
		//initialize chromeoptions
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		
		//initialize webdriver
		
		driver = new ChromeDriver(options);
	}
	
	public WebDriver getDriver() {
		return driver;
	}
	
	public void quitDriver()
	{
		if(driver!=null)
		{
			driver.quit();
		}
	}
}

