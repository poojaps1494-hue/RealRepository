package datadriventesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TestDataScriptTesting {
	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		
		
		FileInputStream fis = new FileInputStream("D:\\Programs\\Programs\\BasicSelenium12\\src\\test\\resources\\Url.Properties");
			Properties prop = new Properties();
			prop.load(fis);
			String URL = prop.getProperty("url");
		FileInputStream fis1 = new FileInputStream("D:\\Programs\\Programs\\BasicSelenium12\\src\\test\\resources\\TsData.xlsx");
			Workbook wb = WorkbookFactory.create(fis1);
			//step 3 take control of the sheet.
			Sheet sh = wb.getSheet("Sheet1");
			
			Row r = sh.getRow(0);
			
			String firstname = wb.getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();
			String lastname = wb.getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue();
			String email = wb.getSheet("Sheet1").getRow(0).getCell(2).getStringCellValue();
			String pwd = wb.getSheet("Sheet1").getRow(0).getCell(3).getStringCellValue();
			String cofmpwd = wb.getSheet("Sheet1").getRow(0).getCell(4).getStringCellValue();
			
			
			WebDriver driver=new ChromeDriver(); 
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get(URL);
			driver.findElement(By.linkText("Register")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("FirstName")).sendKeys(firstname);
			Thread.sleep(2000);
			driver.findElement(By.id("LastName")).sendKeys(lastname);
			Thread.sleep(2000);
			driver.findElement(By.id("Email")).sendKeys(email);
			Thread.sleep(2000);
			driver.findElement(By.id("Password")).sendKeys(pwd);
			Thread.sleep(2000);
			driver.findElement(By.id("ConfirmPassword")).sendKeys(cofmpwd);
			Thread.sleep(2000);
			
			TakesScreenshot ts = (TakesScreenshot) driver;
			File temp = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File("./AmazonSS/ts.png");
			FileHandler.copy(temp, dest);
			
			
			
	}

}
