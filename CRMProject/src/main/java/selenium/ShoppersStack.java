package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class ShoppersStack {
	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://shoppersstack.com/products_page/26");
	driver.findElement(By.id("Check Delivery")).sendKeys("412205");
	driver.findElement(By.id("Check"));
	FluentWait wait = new FluentWait(driver);
	wait.pollingEvery(Duration.ofSeconds(1));
	wait.withTimeout(Duration.ofSeconds(15));
	//wait.until(ExpectedConditions)
	
	driver.quit();
	}
	


}
