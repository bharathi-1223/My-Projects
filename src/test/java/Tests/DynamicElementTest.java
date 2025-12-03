package Tests;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import webdriverSetUp.WebDriverSetUp;

public class DynamicElementTest {
	WebDriver driver;
	WebDriverSetUp webDriverSetup;
	WebDriverWait wait;

	@BeforeMethod
	public void setUp() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Explicit wait
		driver.get("https://www.seleniumeasy.com/lander");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		
	}

	@Test
	public void testDynamicElement() throws InterruptedException {
		List<WebElement> iframes=driver.findElements(By.tagName("iframe"));
		System.out.println("Number of frames: " +iframes.size());
		for(WebElement iframe:iframes)
		{
			driver.switchTo().frame(iframe);
			try
			{
				WebElement link=driver.findElement(By.linkText("Selenium Testing"));
				link.click();
				System.out.println("clicked selenium testing inside frame");
				break;
			}
			catch(NoSuchElementException e)
			{
				driver.switchTo().defaultContent();
			}
		}
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
	

	        // Wait for the search results to be visible
	        List<WebElement> searchResults = driver.findElements(By.cssSelector(".search-results .result-item"));
	        System.out.println("Search results found " +searchResults.size());

	        // Retrieve all the webpage titles and URLs
	        for (WebElement result : searchResults) {
	            System.out.println("Title: " +result.getText());
	            System.out.println("URL: " + result.getAttribute("href"));
	            }

	        // Visit the website of the second search result
	        if (searchResults.size() >= 2) {
	            String secondUrl=searchResults.get(1).getAttribute("href");
	            driver.get(secondUrl);
	        } 
	        
	        }

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
