package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iFrame1 {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));		
		driver.get("https://demoqa.com/frames");
		WebElement ele = driver.findElement(By.xpath("//iframe[@id='frame2']"));
		driver.switchTo().frame(ele);
		WebElement ele1 = driver.findElement(By.id("sampleHeading"));
		System.out.println(ele1.getText());
		
	

}
}