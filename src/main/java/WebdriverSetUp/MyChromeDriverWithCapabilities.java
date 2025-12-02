package WebdriverSetUp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MyChromeDriverWithCapabilities implements Browser {
	public WebDriver driver;

	@Override
	public void intialize() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		options.addArguments("--disable-notifications");
		driver = new ChromeDriver(options);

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
