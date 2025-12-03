package Task3;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Task1_ShadowDOMExample {
	

	
	     WebDriver driver;

	    @BeforeClass
	    public void setUp() {
	        
	       WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	    }

	    @Test
	    public void testSearchBook() throws InterruptedException {
	        // Navigate to the URL
	        driver.get("https://books-pwakit.appspot.com/");

	        // Wait for the page to load completely
	        Thread.sleep(3000);

	        // Use JavaScriptExecutor to access the shadow DOM elements
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        // Retrieve the shadow host element
	        WebElement shadowHost = driver.findElement(By.cssSelector("book-app"));

	        // Retrieve the shadow root
	        WebElement shadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost);

	        // Retrieve the input field inside the shadow DOM
	        WebElement inputField = shadowRoot.findElement(By.cssSelector("input#input"));

	        // Enter the book name into the input field
	        inputField.sendKeys("Selenium");

	        // Retrieve the search button inside the shadow DOM
	        WebElement searchButton = shadowRoot.findElement(By.cssSelector("button#searchButton"));

	        // Click the search button
	        searchButton.click();

	        // Wait for the search results to load
	        Thread.sleep(3000);

	        // Optionally, you can retrieve and print the search results
	        WebElement searchResults = shadowRoot.findElement(By.cssSelector("book-list"));
	        System.out.println(searchResults.getText());
	    }

	    @AfterClass
	    public void tearDown() {
	        // Close the browser
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}
	
	

