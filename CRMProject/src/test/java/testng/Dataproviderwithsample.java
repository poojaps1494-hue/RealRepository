package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dataproviderwithsample {
	public Object[][] logindetail()
	{
		Object[][] objarr=new Object[3][2];
		objarr[0][0]="Varsha";
		objarr[0][1]="Varsha@123";
		objarr[1][0]="divya";
		objarr[1][1]="divya@123";
		objarr[2][0]="manoj";
		objarr[2][1]="manoj@123";
		return objarr;
	}
	
	public void login(String UN,String PWD) throws InterruptedException
	{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("http://49.249.28.218:8098");
	driver.findElement(By.id("username")).sendKeys(UN);
	driver.findElement(By.id("inputPassword")).sendKeys(PWD);
Thread.sleep(2000);
driver.close();
	}
	
}
