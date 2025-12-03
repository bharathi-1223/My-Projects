package Tests;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.DropDownPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import webdriverSetUp.WebDriverSetUp;

public class dropDownSelectionTest {

	WebDriver driver;
	
	DropDownPage dropDownPage;

	@BeforeMethod
	public void setUp() throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		dropDownPage = new DropDownPage(driver);

	}

	@Test
	public void testDropdownSelection() {

		dropDownPage.modernSelectDropDownValues();
		dropDownPage.modernSelectDropDownValues();
		dropDownPage.OldStyleSelectDropdownMenu();
		dropDownPage.Standardmultiselectdropdown();
		dropDownPage.Multiselectdropdown();

	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
