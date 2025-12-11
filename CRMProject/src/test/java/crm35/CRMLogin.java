package crm35;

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
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CRMLogin {

	public static void main(String[] args) throws InterruptedException, IOException {
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\Commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String Browser = prop.getProperty("browser");
		String Url = prop.getProperty("url");
		String Username = prop.getProperty("username");
		String Password = prop.getProperty("password");
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		
	WebDriver driver=null;
	if(Browser.equals("Chrome"))
	{
		driver=new ChromeDriver(settings);
	}
	else if(Browser.equals("Edge"))
	{
		driver=new EdgeDriver();
	}
	else if(Browser.equals("Firefox"))
	{
		driver=new FirefoxDriver();
	}
	FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\CRMTestScript.xlsx");
	Workbook wb = WorkbookFactory.create(fis1);
	String campaignname = wb.getSheet("CRM").getRow(1).getCell(1).getStringCellValue();
	String campaignstatus = wb.getSheet("CRM").getRow(1).getCell(2).getStringCellValue();
	String targetsize = wb.getSheet("CRM").getRow(1).getCell(3).getStringCellValue();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get(Url);
	
	driver.findElement(By.name("username")).sendKeys(Username);
	
	driver.findElement(By.id("inputPassword")).sendKeys(Password);
	
	driver.findElement(By.xpath("//button[@class='btn btn-primary btn-lg btn-block']")).click();
	driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
	driver.findElement(By.xpath("//input[@name='campaignName']")).sendKeys(campaignname);
	driver.findElement(By.name("campaignStatus")).sendKeys(campaignstatus);
	 WebElement size = driver.findElement(By.name("targetSize"));
	 size.clear();
	 size.sendKeys(targetsize);
	 
	 driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
	 WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 wait.until(ExpectedConditions.visibilityOf(toastmsg));
	 String msg=toastmsg.getText();
	 if(msg.contains("NinzaProject")) {
		 System.out.println("campaign is created");
		 
	 }
	 else
	 {
		 System.out.println("campaign is not created");
	 }
	 //WebElement  usericon=driver.findElement(By.xpath("//div[@class='user-icon']"));
	 //Actions act=new Actions(driver);
	 //act.moveToElement(usericon).click().perform();
	// driver.findElement(By.xpath("//div[text()='Logout']")).click();
	 driver.quit();
	}

}
