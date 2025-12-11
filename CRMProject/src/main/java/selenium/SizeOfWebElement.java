package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SizeOfWebElement {
	public static void main(String[] args) throws InterruptedException 
	{
	System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.instagram.com/");
	Thread.sleep(4000);
	WebElement ele = driver.findElement(By.xpath("//input[@type='text']"));
	Thread.sleep(4000);
	Dimension size = ele.getSize();
	Thread.sleep(4000);
	System.out.println(size);
	Thread.sleep(4000);
	System.out.println("Height = "+ size.getHeight());
	Thread.sleep(4000);
	System.out.println("Width = " +size.getWidth());
	}
}
