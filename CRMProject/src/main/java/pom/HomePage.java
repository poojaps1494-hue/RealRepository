package pom;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class HomePage {
	public  HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(linkText = "Campaigns")
	private WebElement campaign;
	
	@FindBy(linkText = "Products")
	private WebElement product;
	
	@FindBy(xpath = "//div[@class='user-icon']")
	private WebElement usericon;
	
	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement createCampaign;
	
	@FindBy(xpath = "//div[text()='Logout ']")
	private WebElement logout;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastmsg;

	
	///Getters
	public WebElement getCamp() {
		return campaign;
	}

	public WebElement getProduct() {
		return product;
	}

	public WebElement getUsericon() {
		return usericon;
	}

	public WebElement getCreateCampaign() {
		return createCampaign;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getToastmsg() {
		return toastmsg;
	}












}
	

