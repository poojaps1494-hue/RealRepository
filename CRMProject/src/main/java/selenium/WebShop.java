package selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebShop {
	public static void main(String[] args) throws InterruptedException, IOException 
	{
	System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(4000);
	driver.findElement(By.id("small-searchterms")).sendKeys("Laptop");
	driver.findElement(By.cssSelector("input[type='submit']")).click();
	Thread.sleep(2000);
	WebElement sz = driver.findElement(By.xpath("//input[@value='Add to cart']"));
	Dimension ele = sz.getSize();
	System.out.println(ele);
	System.out.println("Height :"+ele.getHeight());
	System.out.println("Width :"+ele.getWidth());
	sz.click();
	Thread.sleep(2000);
	driver.findElement(By.linkText("shopping cart")).click();
	WebElement remove = driver.findElement(By.name("removefromcart"));
	System.out.println("Remove checkbox is selected or not :" +remove.isSelected());
	Rectangle remv = remove.getRect();
	System.out.println("Location of remove checkbox : "+remv.getPoint());
	System.out.println("X Coordinates of remove checkbox : "+remv.getX());
	System.out.println("Y Coordinates of remove checkbox : "+remv.getY());
	Thread.sleep(2000);
	driver.findElement(By.name("applydiscountcouponcode")).click();
	Thread.sleep(2000);
	WebElement msg = driver.findElement(By.xpath("//div[@class='message']"));
	System.out.println("Apply coupon msg displayed or not : "+msg.isDisplayed());
	Thread.sleep(2000);
	TakesScreenshot ts = (TakesScreenshot) driver;
	File Temp = ts.getScreenshotAs(OutputType.FILE);
	File Dest=new File("./AmazonSS/WebShop.png");
	FileHandler.copy(Temp, Dest);
	Thread.sleep(2000);
	driver.quit();
	}
}