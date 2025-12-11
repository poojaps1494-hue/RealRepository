package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		
		driver.get("https://www.flipkart.com/");		
		driver.findElement(By.name("q")).sendKeys("shoes");
		
		List<WebElement> ele = driver.findElements(By.cssSelector("li[class='_3D0G9a']"));
		for(WebElement element: ele)
		{
			System.out.println(element.getText());
			if(element.getText().contains("shoes for men"))
			{
				element.click();
				break;	
			}
					
			
		}
}
}