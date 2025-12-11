package selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebPageScreenshot {
	
	
	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Shoes");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//input[@type='submit']")).click();
	TakesScreenshot  ts=(TakesScreenshot)    driver;                                  
    File Temp= ts.getScreenshotAs(OutputType.FILE);
    File Dest=new File("./AmazonSS/Webimage1.png");
    FileHandler.copy(Temp,Dest);
    
	
	
	
	}

}
