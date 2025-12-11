package selenium;
import java.awt.print.Printable;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetBrowserSize {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\pooja\\Downloads\\chrome-win64.exe");
		driver.get("https://www.myntra.com");
		Dimension size =driver.manage().window().getSize();
		System.out.println(size);
		int h=size.getWidth();
		System.out.println("height: "+h);
		int w=size.getWidth();
		System.out.println("width: "+w);

		

	}

}
