package implementationWithPropertyExcel1.copy;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;

import java.util.Map;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.PropertyUtility;

public class CreateCampaignwithContacts {
	
	
	public static void main(String[] args) throws IOException {
		
			PropertyUtility plib = new PropertyUtility();
			String BROWSER = plib.toReadDataFromPropertiesFile("browser");
			String URL = plib.toReadDataFromPropertiesFile("url");
			String USERNAME = plib.toReadDataFromPropertiesFile("username");
			String PASSWORD = plib.toReadDataFromPropertiesFile("password");
			
			ChromeOptions settings=new ChromeOptions();
			Map<String, Object> prefs=new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
			WebDriver driver=null;
			if(BROWSER.equals("Chrome"))
			{
				driver=new ChromeDriver(settings);
			}
			else if(BROWSER.equals("Edge"))
			{
				driver=new EdgeDriver();
			}
			else if(BROWSER.equals("FireFox"))
			{
				driver=new FirefoxDriver();
			}
			
			FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\CRMTestScript.xlsx");
			Workbook wb = WorkbookFactory.create(fis1);
			String campaignname = wb.getSheet("CRM").getRow(1).getCell(1).getStringCellValue();
			String targetsize = wb.getSheet("CRM").getRow(1).getCell(2).getStringCellValue();
			String organizationname = wb.getSheet("CRM").getRow(1).getCell(3).getStringCellValue();
			String title = wb.getSheet("CRM").getRow(1).getCell(4).getStringCellValue();
			String contactname = wb.getSheet("CRM").getRow(5).getCell(3).getStringCellValue();
			String mobile = wb.getSheet("CRM").getRow(1).getCell(6).getStringCellValue();
	driver.manage().window().maximize();	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	driver.get(URL);
	
	driver.findElement(By.name("username")).sendKeys(USERNAME);
	
	driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
	
	driver.findElement(By.xpath("///button[text()='Sign In']")).click();
	driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
	driver.findElement(By.xpath("//input[@name='campaignName']")).sendKeys(campaignname);
	 WebElement size = driver.findElement(By.name("targetSize"));
	 size.clear();
	 size.sendKeys(targetsize);
	 
	driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
	WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 wait.until(ExpectedConditions.visibilityOf(toastmsg));
	 String msg=toastmsg.getText();
	 if(msg.contains("CRM")) {
		 System.out.println("campaign is created");
		 
	 }
	 else
	 {
		 System.out.println("campaign is not created");
	 }
	 driver.findElement(By.linkText("Contacts")).click();
	 WebElement con = driver.findElement(By.xpath("//span[text()='Create Contact']"));
	 WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	 wait1.until(ExpectedConditions.elementToBeClickable(con));
	 driver.findElement(By.name("organizationName")).sendKeys(organizationname);
	 driver.findElement(By.name("title")).sendKeys(title);
	 driver.findElement(By.name("contactName")).sendKeys(contactname);
	 driver.findElement(By.name("mobile")).sendKeys(mobile);
	 driver.findElement(By.xpath("//*[local-name()='svg' and @role='img']")).click();
}
}
