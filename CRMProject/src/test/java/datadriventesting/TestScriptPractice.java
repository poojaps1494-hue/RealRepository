package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScriptPractice {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("D:\\Programs\\Programs\\BasicSelenium12\\src\\test\\resources\\Instagram.xlsx");
		Workbook wb = WorkbookFactory.create(fis);		
		String fname = wb.getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();
		String pwd = wb.getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue();
		
		WebDriver driver=new ChromeDriver(); 
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.instagram.com/");
		driver.findElement(By.name("username")).sendKeys(fname);
		driver.findElement(By.name("password")).sendKeys(pwd);
	}
	

}
