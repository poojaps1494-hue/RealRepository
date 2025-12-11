package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
	
	@Test(enabled=true)
	public void hello()
	{
		Reporter.log("Hello");
	}
	
	@Test(enabled=false)
	public void goodmorning()
	{
		Reporter.log("Hello");
	}
	@Test(enabled=true)
	public void goodevening()
	{
		Reporter.log("Hello");
	}
	
	@Test(enabled=false)
	public void goodnight()
	{
		Reporter.log("Hello");
	}
	
	

}
