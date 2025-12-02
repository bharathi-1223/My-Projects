package factory2;

import org.openqa.selenium.WebDriver;

import WebdriverSetUp.Browser;
import WebdriverSetUp.MyIEDriverWithCapabilities;

public class IEwithcapabilities extends BrowserFactory{

	private WebDriver driver;
	@Override
	public Browser createBrowser() {
		// TODO Auto-generated method stub
		return new MyIEDriverWithCapabilities();
	}
	


}
