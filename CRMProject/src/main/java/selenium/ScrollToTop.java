package selenium;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollToTop {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));		
		driver.get("https://demowebshop.tricentis.com/");
		JavascriptExecutor jse=(JavascriptExecutor) driver;
		jse.executeScript("windows.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(2000);
		jse.executeScript("windows.scrollTo(0,-document.body.scrollHeight)");
}
}