package Tests;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import io.github.bonigarcia.wdm.WebDriverManager;
import webdriverSetUp.WebDriverSetUp;

public class DownLoadAndUploadTests {
	
	WebDriver driver;
	WebDriverSetUp webDriverSetup;
	WebDriverWait wait;
	String downloadPath = System.getProperty("user.dir") + "/downloads";

	@BeforeMethod
	public void setUp() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Explicit wait
		 driver.get(" https://demoqa.com/upload-download");
		 driver.manage().window().maximize();
	

	
	 File downloadDir = new File(downloadPath);
     if (!downloadDir.exists()) {
         downloadDir.mkdir();
     }
}
	
	@Test
    public void testFileUpload() {
        // Locate the file input element and upload a sample file
        WebElement uploadFileInput = driver.findElement(By.id("uploadFile"));
        String filePath = System.getProperty("user.dir") + "/sample.txt";
        uploadFileInput.sendKeys(filePath);

        // Validate file uploaded successfully
        WebElement uploadedFilePath = driver.findElement(By.id("uploadedFilePath"));
        wait.until(ExpectedConditions.visibilityOf(uploadedFilePath));
        Assert.assertTrue(uploadedFilePath.getText().contains("sample.txt"), "File upload failed.");
    }

    @Test
    public void testFileDownload() throws IOException {
        // Click the "Download" button to download file in your working project directory
        WebElement downloadButton = driver.findElement(By.id("downloadButton"));
        downloadButton.click();

        // Wait for the file to be downloaded
        File downloadedFile = new File(downloadPath + "/sampleFile.jpeg");
        wait.until((WebDriver d) -> downloadedFile.exists());

        // Verify file downloaded successfully
        Assert.assertTrue(downloadedFile.exists(), "File downloaded.");

        // Optional: Verify downloaded file is as expected
        byte[] fileContent = Files.readAllBytes(Paths.get(downloadedFile.getAbsolutePath()));
        Assert.assertTrue(fileContent.length > 0, "Downloaded file is empty.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
	
}

