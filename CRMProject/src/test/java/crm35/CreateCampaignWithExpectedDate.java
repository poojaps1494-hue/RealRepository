package crm35;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class CreateCampaignWithExpectedDate {
	
	public static void main(String[] args) throws InterruptedException {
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
	
	driver.findElement(By.xpath("//button[@class='btn btn-primary btn-lg btn-block']")).click();
	driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
	driver.findElement(By.xpath("//input[@name='campaignName']")).sendKeys("NinzaCRMProject");
	driver.findElement(By.name("campaignStatus")).sendKeys("Active");
	 WebElement size = driver.findElement(By.name("targetSize"));
	 size.clear();
	 size.sendKeys("8");
	 
	 
	 Date d = new Date();
		System.out.println(d);
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String currentdate = sim.format(d);
		System.out.println(currentdate);
		Calendar cal = sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 15);
		String expectedDate = sim.format(cal.getTime());
		System.out.println(expectedDate);
		driver.findElement(By.name("expectedCloseDate")).sendKeys(expectedDate);
	 
	 driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
	 WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 wait.until(ExpectedConditions.visibilityOf(toastmsg));
	 String msg=toastmsg.getText();
	 if(msg.contains("NinzaCRMProject")) {
		 System.out.println("campaign is created");
		 
	 }
	 else
	 {
		 System.out.println("campaign is not created");
	 }
	 
	
	 WebElement  usericon=driver.findElement(By.xpath("//div[@class='user-icon']"));
	 Actions act=new Actions(driver);
	 act.moveToElement(usericon).click().perform();
	 driver.findElement(By.xpath("//div[text()='Logout']")).click();
	 driver.close();
}
	

	

}
