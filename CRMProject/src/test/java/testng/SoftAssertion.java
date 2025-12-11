package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	
	@Test
	public void sample()
	{
	String ExpectedTitle="Insta";
	WebDriver driver=new ChromeDriver();	
	driver.manage().window().maximize();
	driver.get("https://www.instagram.com");
	String actualTitle=driver.getTitle();
	SoftAssert soft=new SoftAssert();
	soft.assertEquals(actualTitle, ExpectedTitle);
	System.out.println("STep1");
	driver.quit();
	
}
}
