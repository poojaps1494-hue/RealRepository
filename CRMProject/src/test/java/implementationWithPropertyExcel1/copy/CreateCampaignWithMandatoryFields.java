package implementationWithPropertyExcel1.copy;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import genericUtility.ExcelUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaignWithMandatoryFields {

	
		public static void main(String[] args) throws InterruptedException, IOException {
			
			PropertyUtility plib = new PropertyUtility();
			ExcelUtility elib = new ExcelUtility();
			WebDriverUtility wlib=new WebDriverUtility();
			//Reading Data from Properties file
			
			String Browser = plib.toReadDataFromPropertiesFile("browser");
			String Url = plib.toReadDataFromPropertiesFile("url");
			String Username = plib.toReadDataFromPropertiesFile("username");
			String Password = plib.toReadDataFromPropertiesFile("password");
			
			//Reading data from Excel File
			
			String campaignname = elib.toReadDataFromExcelFile("CRM", 1, 1);
			String campaignstatus= elib.toReadDataFromExcelFile("CRM", 1, 2);
			String targetsize = elib.toReadDataFromExcelFile("CRM", 1, 3);
			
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
		
		wlib.toMaximise(driver);
		//driver.manage().window().maximize();
		wlib.implicitlyWait(driver);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(Url);
		
		//Login
		
		LoginPage lp=new LoginPage(driver);
		lp.getUN().sendKeys(Username);
		lp.getPWD().sendKeys(Password);
		lp.getLOGINBUTTON().click();
		
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaign().click();

		
		//lp.login(Url, Username, Password);
		
		//driver.findElement(By.name("username")).sendKeys(Username);
		//driver.findElement(By.id("inputPassword")).sendKeys(Password);
		//driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		//Creating object for CreateCampaignPage in pom package
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCreateCampaignButton().click();
		ccp.getCampaignName().sendKeys(campaignname+ "randomAlphabets()");
		ccp.getCampaignStatus().sendKeys(campaignstatus);
		WebElement size = ccp.getTargetSize();
		size.clear();
		size.sendKeys(targetsize);
		//driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		//driver.findElement(By.xpath("//input[@name='campaignName']")).sendKeys(campaignname);
		//driver.findElement(By.name("campaignStatus")).sendKeys(campaignstatus);
		// WebElement size = driver.findElement(By.name("targetSize"));
		 //size.clear();
		 //size.sendKeys(targetsize);
		 
		ccp.getCreateCampaignButton().click();
		// driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		
		WebElement toastmsg = hp.getToastmsg();
		 //WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		 wlib.explicitWait(driver, toastmsg);
		 
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 //wait.until(ExpectedConditions.visibilityOf(toastmsg));
		 String msg=toastmsg.getText();
		 if(msg.contains("NinzaProject")) {
			 System.out.println("campaign is created");
			 
		 }
		 else
		 {
			 System.out.println("campaign is not created");
		 }
		 WebElement usericon = hp.getUsericon();
		 //WebElement  usericon=driver.findElement(By.xpath("//div[@class='user-icon']"));
		 wlib.clickOnElement(driver, usericon);
		 hp.getLogout();
		
		 driver.quit();
		}


	}


