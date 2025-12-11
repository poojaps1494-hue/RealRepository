package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WithoutWait {
	public static void main(String[] args) throws InterruptedException {

	System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://www.instagram.com/");
driver.findElement(By.name("username")).sendKeys("spooja96");
driver.findElement(By.xpath("//input[@aria-label='Password']")).sendKeys("Pooja@9458");
driver.findElement(By.xpath("//div[text()='Log in']")).click();
	}

}
