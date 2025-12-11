package configuration;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeSuite;
	import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
import pom.HomePage;
import pom.LoginPage;

import org.testng.annotations.BeforeClass;
	import org.testng.annotations.AfterClass;

	public class BaseClass {
		public WebDriver driver;
		public static WebDriver sdriver; // for listeners purpose

		public	PropertyUtility plib = new PropertyUtility();
		public ExcelUtility elib = new ExcelUtility();
		public WebDriverUtility wlib=new WebDriverUtility();
		public JavaUtility jlib = new JavaUtility();
		
		@BeforeSuite(groups="smoke")
		public void beforeSuite()
		{
			Reporter.log("DB Connection",true);	
		}
		
		@AfterSuite(groups="smoke")
		public void afterSuite()
		{
			Reporter.log("closing DB Connection",true);	
		}
		
		@BeforeTest(groups="smoke")
		public void beforeTest() 
		{
			Reporter.log("used for parallel execution",true);
			
		}
		 
		@AfterTest(groups="smoke")
		public void afterTest()
		{
			Reporter.log("used for parallel execution",true);
		}
		//@Parameters("BROWSER")
		@BeforeClass(groups="smoke")
		public void beforeClass() throws IOException
		{
			//String Browser=browser;
			//String Browser = plib.toReadDataFromPropertiesFile("browser");
			String Browser = System.getProperty("browser");   // for reading common date i.e.browser from command line
			ChromeOptions settings=new ChromeOptions();
			Map<String, Object> prefs=new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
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
			
			sdriver=driver;// for listeners purpose
			wlib.toMaximise(driver);
			//driver.manage().window().maximize();
			wlib.implicitlyWait(driver);
		}
		
	@AfterClass(groups="smoke")
	public void afterClass()
		{
			driver.close();
		}
		@BeforeMethod
		public void beforeMethod() throws IOException
		{
			String Url = plib.toReadDataFromPropertiesFile("url");
			String Username = plib.toReadDataFromPropertiesFile("username");
			String Password = plib.toReadDataFromPropertiesFile("password");
			driver.get(Url);
			
			//Login
			
			LoginPage lp=new LoginPage(driver);
			lp.getUN().sendKeys(Username);
			lp.getPWD().sendKeys(Password);
			lp.getLOGINBUTTON().click();
			
		}
		
		@AfterMethod(groups="smoke")
		public void afterMethod()
		{
			HomePage hp = new HomePage(driver);
			WebElement usericon = hp.getUsericon();
			 wlib.clickOnElement(driver, usericon);	
			 hp.getLogout();
		}

	}




	
	
	//github-//Pooja@1494shinde  username-///poojaps@1494      //poojaps1494-hue