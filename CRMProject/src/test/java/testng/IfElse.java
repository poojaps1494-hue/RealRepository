package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class IfElse {
	
	@Test
	public void sample()
	{
		String ExpectedTitle="Insta";
		WebDriver driver=new ChromeDriver();	
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com");
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		if(ExpectedTitle.equals(actualTitle))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
		driver.quit();
		}
	

}
