package factory2;



import WebdriverSetUp.Browser;
import WebdriverSetUp.MyFirefoxDriver;

public class FireFoxFactory extends BrowserFactory{

	@Override
	public Browser createBrowser() {
		
		return new MyFirefoxDriver();
	}


}
