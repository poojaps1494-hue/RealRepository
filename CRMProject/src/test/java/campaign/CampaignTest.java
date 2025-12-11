package campaign;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import configuration.BaseClass;
import pom.CreateCampaignPage;
import pom.HomePage;

@Listeners(listener.ListenerImplementation.class)
public class CampaignTest extends BaseClass{
	
	@Test(groups="smoke")
	public void createCampaignWithManadatoryDetailsTest() throws EncryptedDocumentException, IOException
	{
		String campaignname = elib.toReadDataFromExcelFile("CRM", 1, 1);
		String campaignstatus= elib.toReadDataFromExcelFile("CRM", 1, 2);
		String targetsize = elib.toReadDataFromExcelFile("CRM", 1, 3);
	String campaign = campaignname +jlib.randomAlphabets();
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaign().click();	
	CreateCampaignPage ccp = new CreateCampaignPage(driver);
	ccp.getCreateCampaignButton().click();
	ccp.getCampaignName().sendKeys(campaign);
	ccp.getCampaignStatus().sendKeys(campaignstatus);
	WebElement size = ccp.getTargetSize();
	size.clear();
	size.sendKeys(targetsize);
	
	 
	ccp.getCreateCampaignButton().click();
	
	
	WebElement toastmsg = hp.getToastmsg();
	 wlib.explicitWait(driver, toastmsg);
	 
	
	 String msg=toastmsg.getText();
	 System.out.println(msg);
	Assert.assertEquals(msg,  "Campaign "+campaign+" Successfully Added");
	
	 
	}
	
	@Test(groups="smoke")
	public void createCampaignWithStatusTest() throws EncryptedDocumentException, IOException
	{
		

			//Reading data from Excel File
			String campaignname = elib.toReadDataFromExcelFile("CRM", 1, 1);
			String campaignstatus = elib.toReadDataFromExcelFile("CRM", 1, 2);
			String targetsize = elib.toReadDataFromExcelFile("CRM", 1, 3);
			String campaign=campaignname+ jlib.randomAlphabets();
			
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaign().click();
		
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCreateCampaignButton().click();
		ccp.getCampaignName().sendKeys(campaign);
		ccp.getCampaignStatus().sendKeys(campaignstatus);
		WebElement size = ccp.getTargetSize();
		size.clear();
		size.sendKeys(targetsize);
		
		 
		ccp.getCreateCampaignButton().click();
		WebElement toastmsg = hp.getToastmsg();
		 
		 wlib.explicitWait(driver, toastmsg);
		
		 String msg=toastmsg.getText();
		 Assert.assertEquals(msg, "Campaign "+campaign+" Successfully Added");
		
		 
		 
		 
		
	}
	
	@Test(groups="smoke")
	public void createCampaignWithExpectedDateTest() throws IOException
	{
		//Reading data from Excel File
		
		String campaignname = elib.toReadDataFromExcelFile("CRM", 1, 1);
		String campaignstatus = elib.toReadDataFromExcelFile("CRM", 1, 2);
		String targetsize = elib.toReadDataFromExcelFile("CRM", 1, 3);
		String campaign=campaignname+ jlib.randomAlphabets();
		
	HomePage hp = new HomePage(driver);
	CreateCampaignPage ccp = new CreateCampaignPage(driver);
	hp.getCreateCampaign().click();
	ccp.getCampaignName().sendKeys(campaign);
	ccp.getCampaignStatus().sendKeys(campaignstatus);
	
	WebElement size=ccp.getTargetSize();
	 size.clear();
	 size.sendKeys(targetsize);
	 ccp.getExpectedCloseDate().sendKeys(jlib.expectedDate());	
	 ccp.getCreateCampaignButton().click();
	 wlib.explicitWait(driver, size);
	 WebElement toastmsg=hp.getToastmsg();
	 wlib.explicitWait(driver, toastmsg);
	
	 String msg=toastmsg.getText();
	 Assert.assertEquals(msg,  "Campaign "+campaign+" Successfully Added");
	
		
	}

}
