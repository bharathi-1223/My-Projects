package Task3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{
	@Test
	public void loginTest() {
		
		driver.get("https://the-internet.herokuapp.com/login");
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("tomsmith");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("SuperSecretPassword!");
		driver.findElement(By.xpath("//i[text()=' Login']")).click();
		WebElement LoginSucessMsg = driver.findElement(
				By.xpath("//h4[text()='Welcome to the Secure Area. When you are done click logout below.']"));
		String ExpectedMsg = "Welcome to the Secure Area. When you are done click logout below.";
		String actualMsg = LoginSucessMsg.getText();
		Assert.assertEquals(actualMsg, ExpectedMsg);
		
	}

}
