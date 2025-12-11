package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

 
public class WorkingWithGetMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\pooja\\Downloads\\chrome-win64.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		
		String Title = driver.getTitle();
		System.out.println(Title);
		
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		String sourcecode = driver.getPageSource();
		System.out.println(sourcecode);
		driver.quit();

	}

}
