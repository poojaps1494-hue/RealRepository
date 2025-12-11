package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class InstagramLogin {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.instagram.com/");
	Thread.sleep(4000);
	driver.findElement(By.name("username")).sendKeys("spooja96");
	Thread.sleep(4000);
	
	driver.findElement(By.xpath("//input[@aria-label='Password']")).sendKeys("Pooja@9458");
	Thread.sleep(4000);
	driver.findElement(By.xpath("//div[text()='Log in']")).click();
	Thread.sleep(4000);
	
	}
}
