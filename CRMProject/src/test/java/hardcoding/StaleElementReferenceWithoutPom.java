package hardcoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class StaleElementReferenceWithoutPom {
	public static void main(String[] args) {
		
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
	
	WebDriver driver=new ChromeDriver(settings);
	driver.manage().window().maximize();	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	driver.get("http://49.249.28.218:8098/");

	WebElement un = driver.findElement(By.name("username"));
	un.sendKeys("rmgyantra");

	WebElement pw = driver.findElement(By.id("inputPassword"));
	pw.sendKeys("rmgy@9999");
	WebElement button = driver.findElement(By.xpath("//button[text()='Sign In']"));
			button.click();
	driver.navigate().refresh();
	un.sendKeys("rmgyantra");
	pw.sendKeys("rmgy@9999");
	button.click();

		
	}

}
