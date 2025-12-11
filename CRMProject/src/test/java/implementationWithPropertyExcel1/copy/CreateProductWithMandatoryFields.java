package implementationWithPropertyExcel1.copy;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
import pom.HomePage;
import pom.LoginPage;
import pom.ProductPage;

public class CreateProductWithMandatoryFields {
	public static void main(String[] args) throws IOException {
		
		ExcelUtility elib = new ExcelUtility();
		PropertyUtility plib = new PropertyUtility();
		JavaUtility jlib = new JavaUtility();
		WebDriverUtility wlib=new WebDriverUtility();
		
		//Reading Data from Properties file 
		
		String Browser = plib.toReadDataFromPropertiesFile("browser");
		String Url = plib.toReadDataFromPropertiesFile("url");
		String Username = plib.toReadDataFromPropertiesFile("username");
		String Password = plib.toReadDataFromPropertiesFile("password");
		
		//Reading data from Excel File
		
		String productname = elib.toReadDataFromExcelFile("Product", 1, 1);
		String productcat = elib.toReadDataFromExcelFile("Product", 1, 2);
		String QuanTity = elib.toReadDataFromExcelFile("Product", 1, 3);
		String PriCe = elib.toReadDataFromExcelFile("Product", 1, 4);
		String VendorID = elib.toReadDataFromExcelFile("Product", 1, 5);
		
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
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	
	
	LoginPage lp = new LoginPage(driver);
	lp.login(Url, Username, Password);
	
	
	
    //driver.findElement(By.name("username")).sendKeys(Username);
	//driver.findElement(By.id("inputPassword")).sendKeys(Password);
	//driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	ProductPage pp = new ProductPage(driver);
	HomePage hp = new HomePage(driver);
	hp.getProduct().click();
	
	pp.getAddProduct().click();
	pp.getProductName().sendKeys(productname+ jlib.randomNumber());
	WebElement ProductCategory = pp.getProductCategory();
	wlib.selectByVisibleText(ProductCategory, productcat);
	WebElement Quantity = pp.getProductQuantity();
	Quantity.clear();
	Quantity.sendKeys(QuanTity);
	WebElement Price = pp.getProductPrice();
	Price.clear();
	Price.sendKeys(PriCe);
	WebElement	vendorid=pp.getVendorId();
	//driver.findElement(By.linkText("Products")).click();
	//driver.findElement(By.xpath("//span[text()='Add Product']")).click();
	//driver.findElement(By.name("productName")).sendKeys(productname+jlib.randomNumber());
	//WebElement ProductCategory = driver.findElement(By.name("productCategory"));
	//wlib.selectByVisibleText(ProductCategory, productcat);
	//Select sel = new Select(ProductCategory);
	//sel.selectByVisibleText(productcat);
	//WebElement Quantity = driver.findElement(By.name("quantity"));
	//Quantity.clear();
	//Quantity.sendKeys(QuanTity);
	//WebElement Price = driver.findElement(By.name("price"));
	//Price.clear();
	//Price.sendKeys(PriCe);
	//WebElement vendorid = driver.findElement(By.name("vendorId"));
	
	wlib.selectByValue(vendorid, VendorID);
	//wlib.selectByVisibleText(vendorid, VendorID);
	
	//Select sele = new Select(vendorid);
	//sele.selectByVisibleText(VendorID);
	pp.getAddProductButton().click();
	//driver.findElement(By.xpath("//button[text()='Add']")).click();
	WebElement toastmsg=hp.getToastmsg();
	//WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
	wlib.explicitWait(driver, toastmsg);
	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	 //wait.until(ExpectedConditions.visibilityOf(toastmsg));
	 String msg=toastmsg.getText();
	 System.out.println(msg);
	 if(msg.contains("mobile")) {
		 System.out.println("campaign is created");
		 
	 }
	 else
	 {
		 System.out.println("campaign is not created");
	 }	
	 WebElement  usericon= hp.getUsericon();
	// WebElement  usericon=driver.findElement(By.xpath("//div[@class='user-icon']"));
	 wlib.clickOnElement(driver, usericon);
	 hp.getLogout().click();
	 //Actions act=new Actions(driver);
	 //act.moveToElement(usericon).click().perform();
	 //driver.findElement(By.xpath("//div[class='dropdown-item logout']")).click();
	 driver.quit();
	

}
	}
