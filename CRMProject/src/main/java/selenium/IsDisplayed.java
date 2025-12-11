package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayed {
	public static void main(String[] args) throws InterruptedException 
	{
	System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(4000);
	driver.findElement(By.id("small-searchterms")).sendKeys("Laptop");
	driver.findElement(By.cssSelector("input[type='submit']")).click();
	Thread.sleep(4000);
    driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("(//span[@class='cart-label'])[1]")).click();
	Thread.sleep(2000);
	/*WebElement sl = driver.findElement(By.name("removefromcart"));
	System.out.println("Selectedor not :" +sl.isSelected());
	Thread.sleep(2000);
	Rectangle size = sl.getRect();
	System.out.println("X cordinates : "+ size.getX());
	System.out.println("X cordinates : "+ size.getY());
	WebElement sd = driver.findElement(By.name("applydiscountcouponcode"));
	Thread.sleep(2000);
	System.out.println("Enabled or Not :" +sd.isEnabled());
	Thread.sleep(2000);*/
			}
}