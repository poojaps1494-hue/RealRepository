package testng;


import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationProgram {
	
	@Test
	public void testcase()
	{
		Reporter.log("Hello",true);
	}
	@Test
	public void testcase1()
	{
		Reporter.log("HelloHello",true);
	}
	@Test
	public void testcase2()
	{
		Reporter.log("Hello pooja",true);
	}
	
	@BeforeSuite
	public void beforeSuite()
	{
		Reporter.log("DB Connection",true);	
	}
	
	@AfterSuite
	public void afterSuite()
	{
		Reporter.log("closing DB Connection",true);	
	}
	
	@BeforeTest
	public void beforeTest() 
	{
		Reporter.log("used for parallel execution",true);
		
	}
	 
	@AfterTest
	public void afterTest()
	{
		Reporter.log("used for parallel execution",true);
	}
	
@org.testng.annotations.BeforeClass
	public void beforeClass()
	{
		Reporter.log("launching the Browser",true);
	}
	
@org.testng.annotations.AfterClass	
public void afterClass()
	{
		Reporter.log("Closing the browser",true);
	}
	@BeforeMethod
	public void beforeMethod()
	{
		Reporter.log("Login",true);
	}
	
	@AfterMethod
	public void afterMethod()
	{
		Reporter.log("Logout",true);
	}

}
