package crm35;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignwithContacts {
	public static void main(String[] args) {
		
			ChromeOptions settings=new ChromeOptions();
			Map<String, Object> prefs=new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
			
		System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
		WebDriver driver=new ChromeDriver(settings);
	driver.manage().window().maximize();	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	driver.get("http://49.249.28.218:8098/ ");
	
	driver.findElement(By.name("username")).sendKeys("rmgyantra");
	
	driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
	
	driver.findElement(By.xpath("//button[@class='btn btn-primary btn-lg btn-block']")).click();
	driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
	driver.findElement(By.xpath("//input[@name='campaignName']")).sendKeys("Pooja");
	 WebElement size = driver.findElement(By.name("targetSize"));
	 size.clear();
	 size.sendKeys("8");
	 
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
	 driver.findElement(By.linkText("Contacts")).click();
	 WebElement con = driver.findElement(By.xpath("//span[text()='Create Contact']"));
	 WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	 wait1.until(ExpectedConditions.elementToBeClickable(con));
	 driver.findElement(By.name("organizationName")).sendKeys("Qspiders");
	 driver.findElement(By.name("title")).sendKeys("Test Engineer");
	 driver.findElement(By.name("contactName")).sendKeys("Poojap");
	 driver.findElement(By.name("mobile")).sendKeys("9635431155");
	 driver.findElement(By.xpath("//*[local-name()='svg' and @role='img']")).click();
}
}
