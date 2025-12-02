package factory;

import org.openqa.selenium.bidi.module.Browser;

import WebdriverSetUp.MyChromeDriver;
import WebdriverSetUp.MyFirefoxDriver;
import WebdriverSetUp.MyIeDriver;

public class BrowserFactory {
	
	public static WebdriverSetUp.Browser getBrowser(String browserType)
	{
		switch(browserType.toLowerCase())
		{
		case "chrome":
			return new MyChromeDriver();
		case "firefox":
		   return new MyFirefoxDriver();
		case "ie":
			return new MyIeDriver();
		default:
			throw new IllegalArgumentException("unknown browser type:" +browserType);
		
		}
	}

}
