package WebdriverSetUp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MyFirefoxDriver implements Browser {
	private WebDriver driver;

	@Override
	public void intialize() {

		WebDriverManager.firefoxdriver().setup();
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
