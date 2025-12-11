package practiceSelenium;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CreateCampaignWithLeads {

	public static void main(String[] args) {
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
	
	WebDriver driver=new ChromeDriver(settings);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
	driver.get("http://49.249.28.218:8098/");
	driver.findElement(By.id("username")).sendKeys("rmgyantra");
	driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
	driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	driver.findElement(By.linkText("Leads")).click();
	driver.findElement(By.xpath("//span[text()='Create Lead']")).click();
	driver.findElement(By.name("name")).sendKeys("Siyya");
	driver.findElement(By.name("company")).sendKeys("mPhtatek");
	driver.findElement(By.name("leadSource")).sendKeys("Technical");
	driver.findElement(By.name("industry")).sendKeys("Information Technology");
	WebElement revenue = driver.findElement(By.name("annualRevenue"));
	revenue.clear();
	revenue.sendKeys("1L");
	
	WebElement noOfemp = driver.findElement(By.name("noOfEmployees"));
	noOfemp.clear();
	noOfemp.sendKeys("10");
	driver.findElement(By.name("phone")).sendKeys("9822177646");
	driver.findElement(By.name("leadStatus")).sendKeys("Active");
	driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
	driver.getWindowHandles();
	
	driver.findElement(By.xpath("(//button[@class='select-btn'])[1]")).click();
	driver.findElement(By.xpath("//button[text()='Create Lead']")).click();
	}

}
