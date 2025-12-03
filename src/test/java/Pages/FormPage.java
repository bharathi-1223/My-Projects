package Pages;


import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FormPage {

	private WebDriver driver;

	public FormPage(WebDriver driver) {
		super();
		this.driver = driver;
	}

	// locators

	public By firstNameField = By.xpath("//input[@id='firstName']");
	public By lastNameField = By.xpath("//input[@id='lastName']");
	public By emailField = By.xpath("//input[@id='userEmail']");
	public By genderRadioBtn = By.xpath("//label[text()='Male']");
	private By mobileField = By.xpath("//input[@id='userNumber']");
	private By dateOfBirthInput = By.xpath("//div[@aria-label='Choose Tuesday, June 17th, 2025']");
	private By subjectsField = By.id("subjectsInput");
	private By hobbiesCheckbox = By.xpath("//label[text()='Sports']");
	private By uploadPictureButton = By.id("uploadPicture");
	private By currentAddressField = By.id("currentAddress");
	private By stateDropdown = By.xpath("(//div[@class=' css-tlfecz-indicatorContainer'])[1]");
	private By cityDropdown = By.xpath("(//div[@class=' css-tlfecz-indicatorContainer'])[2]");
	private By submitButton = By.id("submit");
	private By successMessage = By.id("example-modal-sizes-title-lg");
	private By submittedValues = By.cssSelector("tbody tr td:nth-child(2)");

	// Methods

	public void formFilling() throws InterruptedException {

		driver.findElement(firstNameField).sendKeys("James");
		driver.findElement(lastNameField).sendKeys("marriot");
		driver.findElement(emailField).sendKeys("james@gmail.com");
		Thread.sleep(1000);
		driver.findElement(genderRadioBtn).click();
		driver.findElement(mobileField).sendKeys("9008877665");
		
		driver.findElement(dateOfBirthInput).click();
		Thread.sleep(1000);
		driver.findElement(subjectsField).sendKeys("Java");
		Thread.sleep(1000);
		driver.findElement(hobbiesCheckbox).click();
		
		driver.findElement(uploadPictureButton)
				.sendKeys("\"C:\\Users\\BharathiMentada\\Pictures\\Screenshots\\Screenshot 2025-05-06 151700.png\"");
		driver.findElement(currentAddressField).sendKeys("NY Street1 123/98");
		WebElement stateInput = driver.findElement(stateDropdown);
		stateInput.sendKeys("haryana");
		stateInput.sendKeys("\n");
		WebElement cityInput = driver.findElement(cityDropdown);
		cityInput.sendKeys("Delhi");
		cityInput.sendKeys("\n");

		driver.findElement(submitButton).click();

	}

	public String getSuccessMessage() {
		return driver.findElement(successMessage).getText();
	}

	public String[] getSubmittedValues() {
		return driver.findElements(submittedValues).stream().map(WebElement::getText).toArray(String[]::new);
	}

	public void formDetailsValidation() {

		assertEquals("Thanks for submitting the form", getSuccessMessage());
		String[] submittedValues = getSubmittedValues();
		assertEquals("James marriot", submittedValues[0]);
		assertEquals("james@gmail.com", submittedValues[1]);
		assertEquals("Female", submittedValues[2]);
		assertEquals("9008877665", submittedValues[3]);
		assertEquals("23 Aug,2001", submittedValues[4]);
		assertEquals("Java", submittedValues[5]);
		assertEquals("Sports", submittedValues[6]);
		assertTrue(submittedValues[7].contains("Screenshot 2025-05-06 151700.png"));
		assertEquals("NY Street1 123/98", submittedValues[8]);
		assertEquals("haryana Delhi", submittedValues[9]);
	}

}
