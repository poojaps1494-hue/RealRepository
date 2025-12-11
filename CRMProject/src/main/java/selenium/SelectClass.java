package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClass {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver","C:\\Users\\pooja\\Downloads\\chrome-win64.exe" );
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));		
		driver.get("https://www.selenium.dev/selenium/web/formPage.html");
		WebElement two = driver.findElement(By.name("selectomatic"));
		WebElement four = driver.findElement(By.name("select_with_spaces"));
		WebElement nothing = driver.findElement(By.xpath("//select[@fdprocessedid='d2c29i']"));
		
		
		Select opt1 = new Select(two);
		Select opt2 = new Select(four);
		Select opt3 = new Select(nothing);
		Thread.sleep(2000);
		opt1.selectByValue("two");
		opt2.selectByIndex(2);
		opt3.selectByVisibleText("nothing");
		driver.quit();
		}
}
