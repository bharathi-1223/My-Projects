package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class DropDownPage {

	private WebDriver driver;

	public DropDownPage(WebDriver driver) {
		super();
		this.driver = driver;
	}

	public void modernSelectDropDownValues() {
		WebElement modernSelectDropdown = driver.findElement(By.id("withOptGroup"));
		modernSelectDropdown.click();
		WebElement modernSelectOption = driver.findElement(By.xpath("//div[text()='Group 1, option 1']"));
		modernSelectOption.click();
		//Assert.assertEquals(modernSelectDropdown.getText(), "Group 1, option 1");
	}

	public void modenrSelectOneDropDownValue() {
		WebElement modernSelectOneDropdown = driver.findElement(By.id("selectOne"));
		modernSelectOneDropdown.click();
		WebElement modernSelectOneOption = driver.findElement(By.xpath("//div[text()='Dr.']"));
		modernSelectOneOption.click();
		Assert.assertEquals(modernSelectOneDropdown.getText(), "Dr.");
	}

	public void OldStyleSelectDropdownMenu() {
		Select oldStyleSelectDropdown = new Select(driver.findElement(By.id("oldSelectMenu")));
		oldStyleSelectDropdown.selectByVisibleText("Purple");
		Assert.assertEquals(oldStyleSelectDropdown.getFirstSelectedOption().getText(), "Purple");
	}

	public void Multiselectdropdown() {
		WebElement multiSelectDropdown = driver.findElement(By.xpath("//div[@class='css-2b097c-container']"));
		multiSelectDropdown.click();
		WebElement multiSelectOption1 = driver.findElement(By.xpath("//div[text()='Green']"));
		multiSelectOption1.click();
		WebElement multiSelectOption2 = driver.findElement(By.xpath("//div[text()='Blue']"));
		multiSelectOption2.click();
		List<WebElement> selectedOptions = driver.findElements(By.xpath("//div[@class='css-1rhbuit-multiValue']"));
		Assert.assertTrue(selectedOptions.stream().anyMatch(option -> option.getText().equals("Green")));
		Assert.assertTrue(selectedOptions.stream().anyMatch(option -> option.getText().equals("Blue")));
	}

	public void Standardmultiselectdropdown() {
		Select standardMultiSelectDropdown = new Select(driver.findElement(By.id("cars")));
		standardMultiSelectDropdown.selectByVisibleText("Volvo");
		standardMultiSelectDropdown.selectByVisibleText("Saab");
		List<WebElement> selectedCars = standardMultiSelectDropdown.getAllSelectedOptions();
		Assert.assertTrue(selectedCars.stream().anyMatch(option -> option.getText().equals("Volvo")));
		Assert.assertTrue(selectedCars.stream().anyMatch(option -> option.getText().equals("Saab")));
	}

}
