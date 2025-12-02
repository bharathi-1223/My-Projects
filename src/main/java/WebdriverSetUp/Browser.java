package WebdriverSetUp;

import org.openqa.selenium.WebDriver;

public interface Browser {
	void intialize();
	void quit();
	WebDriver getDriver();
	 

}
