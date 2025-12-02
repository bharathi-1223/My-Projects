package WebdriverSetUp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MyChromeDriver implements Browser {
	private WebDriver driver;

	@Override
	public void intialize() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();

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
