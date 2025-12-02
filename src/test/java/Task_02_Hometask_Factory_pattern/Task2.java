package Task_02_Hometask_Factory_pattern;

import WebdriverSetUp.Browser;
import factory2.BrowserFactory;
import factory2.ChromeFactory;
import factory2.ChromeFactoryWithCapabilities;

public class Task2 {
	public static void main(String args[]) {
		BrowserFactory factory = new ChromeFactory();
		Browser browser = factory.createBrowser();
		browser.intialize();

		browser.getDriver().get("https://demoqa.com/upload-download");
		browser.quit();

		BrowserFactory factoryWithCapabilities = new ChromeFactoryWithCapabilities();
		Browser browserWithCapabilities = factoryWithCapabilities.createBrowser();
		browserWithCapabilities.intialize();
		browserWithCapabilities.getDriver().get("https://demoqa.com/upload-downloadm");
		browserWithCapabilities.quit();
	}

}
