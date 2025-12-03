package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecureAreaPage {
	
	private WebDriver driver;

	public SecureAreaPage(WebDriver driver) {
		super();
		this.driver = driver;
	}
	
	//Locators
	public By LoginSucessMsg=By.xpath("//h2[text()=' Secure Area']");
	public By btnLogout=By.xpath("//i[text()=' Logout']");
	public By logOutSucessMsg=By.xpath("//div[@class='flash success']");
	
	public String getSuccessMessage()
	{
		return driver.findElement(LoginSucessMsg).getText();
	}

	public void clickLogoutButton() {
        driver.findElement(btnLogout).click();
    }
}
