package selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot1 {
	public static void main(String[] args) throws InterruptedException, IOException {
	System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(3000);
driver.findElement(By.id("small-searchterms")).sendKeys("Computer");
Thread.sleep(3000);
driver.findElement(By.xpath("//input[@value='Search']")).click();
TakesScreenshot  ts=(TakesScreenshot)   driver;                                  
File Temp= ts.getScreenshotAs(OutputType.FILE);
File Dest=new File("./AmazonSS/Webimage2.png");
FileHandler.copy(Temp,Dest);
Thread.sleep(2000);
driver.navigate().back();

WebElement ele = driver.findElement(By.xpath("//input[@value='Search']"));
Thread.sleep(2000);
File Temp1= ele.getScreenshotAs(OutputType.FILE);
File Dest1=new File("./AmazonSS/img.png");
FileHandler.copy(Temp1,Dest1);
Thread.sleep(2000);


}
}