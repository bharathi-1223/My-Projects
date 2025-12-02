package factory2;

import org.openqa.selenium.WebDriver;

import WebdriverSetUp.Browser;
import WebdriverSetUp.MyChromeDriverWithCapabilities;

public class ChromeFactoryWithCapabilities extends BrowserFactory{
public WebDriver driver;
	@Override
	public Browser createBrowser() {
		
		return new MyChromeDriverWithCapabilities();
	}

}
