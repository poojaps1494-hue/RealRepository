package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
	
	@Test
	public void sample()
	{
		String ExpectedTitle="Insta";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com");
		String actualTitle=driver.getTitle();
		Assert.assertEquals(actualTitle, ExpectedTitle);
		System.out.println("Step1");
		driver.quit();
		
	}
	
}
