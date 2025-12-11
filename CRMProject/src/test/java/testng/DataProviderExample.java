package testng;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderExample {
	@DataProvider
	public Object[][] logindetail() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src\\test\\resources\\CRMTestScript.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet2");
		int rowcount=sh.getLastRowNum();
		Object[][] objarr = new Object[2][2];
		
		for(int i=0; i<rowcount; i++)
		{
			objarr[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
			objarr[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
			
		}
		return objarr;
		
	}
	
	@Test(dataProvider = "logindetail")
	public void login(String phone,String version) throws InterruptedException
	{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://www.flipkart.com/");
	driver.findElement(By.name("q")).sendKeys(phone+version);
	driver.findElement(By.xpath("//*[name()='svg' and @width='24']")).click();
	
	Thread.sleep(2000);
	driver.close();
	}

}
