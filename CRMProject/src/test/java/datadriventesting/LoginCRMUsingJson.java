package datadriventesting;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginCRMUsingJson {

	public static void main(String[] args) throws IOException, ParseException {
		JSONParser jsonparser = new JSONParser();
		FileReader reader = new FileReader("./src\\test\\resources\\CommonData.json");
		Object javaobj = jsonparser.parse(reader);
		JSONObject obj = (JSONObject) javaobj;
		String User = obj.get("uname").toString();
		String pwd = obj.get("Pwd").toString();
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
	
	WebDriver driver=new ChromeDriver(settings);
	driver.manage().window().maximize();	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	driver.get("http://49.249.28.218:8098/");
	
	WebElement Uname = driver.findElement(By.id("username"));
	Uname.sendKeys(User);
	WebElement Pwd = driver.findElement(By.id("inputPassword"));
	Pwd.sendKeys(pwd);
	driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	driver.quit();
	}

}
