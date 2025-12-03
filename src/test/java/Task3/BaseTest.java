 []\package Task3;

import org.bouncycastle.jce.spec.ECNamedCurveGenParameterSpec;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;


import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	protected WebDriver driver;
	
	@Parameters("browser")
	@BeforeMethod
	public void setUp(String browser)
	{
		switch(browser.toLowerCase())
		{
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			break;
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
			break;
		case "edge":
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
			break;
		default:
			throw new IllegalArgumentException("Unsupported browser: " +browser);
		
		}
		
		driver.manage().window().maximize();
		
	}
	
	@AfterMethod
	public void quit()
	{
		if(driver!=null)
		{
			driver.quit();
		}
	}
	

}
