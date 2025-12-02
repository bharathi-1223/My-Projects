package WebdriverSetUp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MyFireFoxDriverWithCapabilities implements Browser {

	private WebDriver driver;

	@Override
	public void intialize() {
		WebDriverManager.firefoxdriver().setup();
		FirefoxOptions options = new FirefoxOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--disable-notifications");
		driver = new FirefoxDriver();
	}

	@Override
	public void quit() {
		if (driver != null) {
			driver.quit();
		}

	}

	public WebDriver getDriver() {
		return driver;
	}

}
