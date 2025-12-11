package datadriventesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CommonDataTesting {
	public static void main(String[] args) throws IOException {
	FileInputStream fis = new FileInputStream("D:\\Programs\\Programs\\BasicSelenium12\\src\\test\\resources\\CD.properties");
	Properties prop = new Properties();
	prop.load(fis);
	  String URL = prop.getProperty("url");
	  String Username = prop.getProperty("username");
	  String pwd = prop.getProperty("password");
	  WebDriver driver=new ChromeDriver(); 
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get(URL);
	driver.findElement(By.name("username")).sendKeys(Username);
	driver.findElement(By.name("password")).sendKeys(pwd);
	TakesScreenshot ts = (TakesScreenshot) driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File dest = new File("./AmazonSS/commondata.png");
	FileHandler.copy(temp, dest);
	}
	
}
