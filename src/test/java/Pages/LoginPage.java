package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;

	public LoginPage(WebDriver driver) {
		super();
		this.driver = driver;
	}
	
	//Locators
	
	private By usernameField=By.xpath("//input[@name='username']");
	private By passwordField=By.xpath("//input[@name='password']");
	private By btnLogin=By.xpath("//i[text()=' Login']");
	public By loginErrorMsg=By.xpath("//div[@id='flash']");
	
	public String getErrorMessage()
	{
		return driver.findElement(loginErrorMsg).getText();
	}

	public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(btnLogin).click();
}
}
