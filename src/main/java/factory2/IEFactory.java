package factory2;

import org.openqa.selenium.WebDriver;

import WebdriverSetUp.Browser;
import WebdriverSetUp.MyIeDriver;

public class IEFactory extends BrowserFactory{
private WebDriver driver;
	@Override
	public Browser createBrowser() {
		// TODO Auto-generated method stub
		return new MyIeDriver();
	}


}
