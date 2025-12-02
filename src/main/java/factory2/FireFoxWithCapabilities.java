package factory2;

import org.openqa.selenium.WebDriver;

import WebdriverSetUp.Browser;
import WebdriverSetUp.MyFireFoxDriverWithCapabilities;

public class FireFoxWithCapabilities extends BrowserFactory{
private WebDriver driver;
	@Override
	public Browser createBrowser() {
		// TODO Auto-generated method stub
		return new MyFireFoxDriverWithCapabilities();
	}


}
