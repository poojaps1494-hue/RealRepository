package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver","C:\\\\Users\\\\pooja\\\\Downloads\\\\chrome-win64.exe" );
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.findElement(By.xpath("//input[contains(@name,'email')]")).sendKeys("poojapshinde1494@gmail.com");
	driver.findElement(By.xpath("//input[contains(@type,'password')]")).sendKeys("Pooja@9458");
	driver.findElement(By.name("login")).click();
	WebElement text = driver.findElement(By.xpath("//div[contains(@class,'_9ay7')]"));
	System.out.println(text.getText());
	driver.findElement(By.linkText("Find your account and log in.")).click();
	//driver.quit();
	
	
	}
}



