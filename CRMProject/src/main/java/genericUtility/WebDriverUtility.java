package genericUtility;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	public void toMaximise(WebDriver driver)
	{
		driver.manage().window().maximize();
		
	}
	public void implicitlyWait(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(70));
	}
	public void getSizes(WebDriver driver){
		driver.manage().window().getSize();
		
	}
	
	public void explicitWait(WebDriver driver,WebElement element )
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void selectByIndex(WebElement element,int index)
	{
		Select sel=new Select(element);
		sel.selectByIndex(index);
		
	}
	public void selectByValue(WebElement element,String value)
	{
		Select sel=new Select(element);
		sel.selectByValue(value);
	}
	
	public void selectByVisibleText(WebElement element,String text)
	{
		Select sel=new Select(element);
		sel.selectByValue(text);
	}
	
	public void mouseHover(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	public void dragAndDrop(WebDriver driver,WebElement source,WebElement target)
	{
		Actions act=new Actions(driver);
		act.dragAndDrop(source, target).perform();
	}
	public void scrollToElement(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.scrollToElement(element).perform();
		
	}
	public void scrollByAmount(WebDriver driver,int x,int y)
	{
		Actions act=new Actions(driver);
		act.scrollByAmount(x, y).perform();
		
	}
	public void clickOnElement(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.moveToElement(element).click().perform();
	}
	public void clickAndHold(WebDriver driver,WebElement Target)
	{
		Actions act=new Actions(driver);
		act.clickAndHold(Target).perform();
	}
	
	public void framebyindex(WebDriver driver,int index)
	{
		driver.switchTo().frame(index);
		
	}
	public void switchToFrame(WebDriver driver,String name)
	{
		driver.switchTo().frame(name);
		
	}
	public void switchToFrame(WebDriver driver,WebElement element)
	{
		driver.switchTo().frame(element);
		
	}
	
	public void doubleClickOnElement(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.doubleClick(element).perform();
	}
	
	public void switchToAlertAndAccept(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}
	public void switchToAlertAndDissmiss(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();;
	}
	public void switchToAlertAndSendKeys(WebDriver driver,String text)
	{
		driver.switchTo().alert().sendKeys(text);
	}
	
	public String switchToAlertAndGetText(WebDriver driver)
	{
		String text = driver.switchTo().alert().getText();
		return text;
	}
	
	
	
	
	
	
	
	public void defaultContent(WebDriver driver)
	{
		driver.switchTo().defaultContent();
	}
	public void setPos(WebDriver driver)
	{
		driver.manage().window().setPosition(null);
	}
	

	public void closeBrowser(WebDriver driver)
	{
		driver.close();
	}
	
	public String title(WebDriver driver)
	{
		
		String str = driver.getTitle();
		return str;
	}
	
	public String windowHandle(WebDriver driver)
	{
		String id = driver.getWindowHandle();
		return id;
	}
	public String currentUrl(WebDriver driver)
	{
		
		String url = driver.getCurrentUrl();
		return url;
	}
	public void sdsj(WebDriver driver)
	{
		driver.manage().window().getSize();
	}
}
