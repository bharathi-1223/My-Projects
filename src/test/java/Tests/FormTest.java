package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.FormPage;
import io.github.bonigarcia.wdm.WebDriverManager;


public class FormTest {
	
	WebDriver driver;
	
	FormPage formPage;
	
	@BeforeMethod
	public void setUp() throws InterruptedException {

    WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
	driver.get(" https://demoqa.com/automation-practice-form");
	driver.manage().window().maximize();
	Thread.sleep(1000);
	formPage= new FormPage(driver);
	
	}
	
	@Test
	public void tesFormSubmission() throws InterruptedException
	{
		formPage.formFilling();
		formPage.formDetailsValidation();
		
	}
	

	@AfterMethod
	public void quit() {
		driver.quit();
	}
	
}
