package factory2;

import org.openqa.selenium.WebDriver;

import WebdriverSetUp.Browser;
import WebdriverSetUp.MyChromeDriver;

public class ChromeFactory extends BrowserFactory {
private WebDriver driver;
	@Override
	public Browser createBrowser() {

		return new MyChromeDriver();
	}


}
