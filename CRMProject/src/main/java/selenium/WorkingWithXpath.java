package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithXpath {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver","C:\\\\Users\\\\pooja\\\\Downloads\\\\chrome-win64.exe" );
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(4000);
	driver.findElement(By.xpath("//input[@type='button' and @value='Vote']")).click();
	driver.quit();
	
	}
}
