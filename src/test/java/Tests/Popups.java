package Tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Popups {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts#google_vignette");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	}

	@Test
	public void simpleAlert()
	{
		driver.findElement(By.xpath("//button[@id='alertButton']")).click();
		Alert alert=driver.switchTo().alert();
		String alerText=alert.getText();
		Assert.assertEquals(alerText, "You clicked a button");
		alert.accept();
	}
	
	@Test
	public void timedAlert() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[@id='timerAlertButton']")).click();
		Thread.sleep(1000);
		Alert alert=driver.switchTo().alert();
		String alerText=alert.getText();
		Assert.assertEquals(alerText, "This alert appeared after 5 seconds");
		alert.accept();
		
	}
	
	@Test
	public void confirmAlertCancle() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[@id='confirmButton']")).click();
		Thread.sleep(1000);
		Alert alert=driver.switchTo().alert();
		String alerText=alert.getText();
		Assert.assertEquals(alerText, "Do you confirm action?");
		alert.dismiss();
		String result=driver.findElement(By.xpath("//span[@id='confirmResult']")).getText();
		Assert.assertTrue(result.contains("You selected Cancel"));
		

	}
	
	@Test
	public void promptAlert() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[@id='promtButton']")).click();
		Thread.sleep(1000);
		Alert alert=driver.switchTo().alert();
		String alerText=alert.getText();
		Assert.assertEquals(alerText, "Please enter your name");
		String input="selenium";
		alert.sendKeys(input);
		alert.accept();
		String result=driver.findElement(By.xpath("//span[@id='promptResult']")).getText();
		Assert.assertTrue(result.contains(input));
		
	}
	
	@AfterMethod
	public void quit()
	{
		driver.quit();
	}
}

