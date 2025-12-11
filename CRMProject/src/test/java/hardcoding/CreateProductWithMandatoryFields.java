package hardcoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateProductWithMandatoryFields {
	public static void main(String[] args) {
		Random rand=new Random();
		int number=rand.nextInt(1000);
		
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
	WebDriver driver=new ChromeDriver(settings);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("http://49.249.28.218:8098/ ");
    driver.findElement(By.name("username")).sendKeys("rmgyantra");
	driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
	driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	driver.findElement(By.linkText("Products")).click();
	driver.findElement(By.xpath("//span[text()='Add Product']")).click();
	driver.findElement(By.name("productName")).sendKeys("mobile"+number);
	WebElement productCategory = driver.findElement(By.name("productCategory"));
	Select sel = new Select(productCategory);
	sel.selectByVisibleText("Electricals");
	WebElement Quantity = driver.findElement(By.name("quantity"));
	Quantity.clear();
	Quantity.sendKeys("10");
	WebElement vendorid = driver.findElement(By.name("vendorId"));
	Select sele = new Select(vendorid);
	sele.selectByVisibleText("Vendor_96463 - (Electronics)");
	driver.findElement(By.xpath("//button[text()='Add']")).click();
	WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	 wait.until(ExpectedConditions.visibilityOf(toastmsg));
	 String msg=toastmsg.getText();
	 System.out.println(msg);
	 if(msg.contains("mobile")) {
		 System.out.println("campaign is created");
		 
	 }
	 else
	 {
		 System.out.println("campaign is not created");
	 }
	 WebElement  usericon=driver.findElement(By.xpath("//div[@class='user-icon']"));
	 Actions act=new Actions(driver);
	 act.moveToElement(usericon).click().perform();
	 driver.findElement(By.xpath("//div[class='dropdown-item logout']")).click();
	 driver.close();
	

}
	}
