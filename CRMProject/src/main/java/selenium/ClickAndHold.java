package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));		
		driver.get("https://yonobusiness.sbi/yonobusinesslogin");
		driver.findElement(By.id("userName")).sendKeys("Pooja");
		driver.findElement(By.id("password")).sendKeys("pooja123");
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.xpath("(//img[@loading='lazy'])[7]"));
		Actions act = new Actions(driver);
		act.clickAndHold(ele).perform();
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("(//img[@loading='lazy'])[7]"));
		act.release(ele1).perform();
		driver.quit();
}
}
