package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithMaximize {

	public static void main(String[] args) {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\pooja\\Downloads\\chrome-win64.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com");

	}

}
