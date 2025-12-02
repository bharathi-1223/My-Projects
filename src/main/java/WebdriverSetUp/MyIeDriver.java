package WebdriverSetUp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MyIeDriver implements Browser {
	private WebDriver driver;

	@Override
	public void intialize() {
		WebDriverManager.iedriver().setup();
		driver = new InternetExplorerDriver();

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
