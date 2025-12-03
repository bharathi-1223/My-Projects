package Tests;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import Pages.LoginPage;
import Pages.SecureAreaPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import webdriverSetUp.WebDriverSetUp;

public class LoginTest {

	WebDriver driver;
	LoginPage loginPage;
	SecureAreaPage secureAreaPage;

	@BeforeMethod
	public void setUp() throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		loginPage = new LoginPage(driver);
		secureAreaPage = new SecureAreaPage(driver);

	}

	@Test
	public void loginWithValidCredentials() {

		loginPage.enterUsername("tomsmith");
		loginPage.enterPassword("SuperSecretPassword!");
		loginPage.clickLoginButton();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(secureAreaPage.LoginSucessMsg));

		secureAreaPage.clickLogoutButton();

		wait.until(ExpectedConditions.visibilityOfElementLocated(secureAreaPage.logOutSucessMsg));
		assertTrue(secureAreaPage.getSuccessMessage().contains("You logged out of the secure area!"),
				"Logout successful!");
	}

	@Test
	public void testInvalidLogin() {
		loginPage.enterUsername("user1");
		loginPage.enterPassword("password");
		loginPage.clickLoginButton();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.loginErrorMsg));

		assertTrue(
				loginPage.getErrorMessage().contains("Your username is invalid!")
						|| loginPage.getErrorMessage().contains("Your password is invalid!"),
				"Unsuccessful login message verified!");
	}

	@AfterMethod
	public void quit() {
		driver.quit();
	}

}
