package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOn {
	
	@Test 
	public void createAccount()
	{
		Reporter.log("Create Account",true);
	}
	
	@Test (dependsOnMethods = "createAccount")
	public void updateAccount()
	{
		Reporter.log("Update Account",true);
	}

	
	@Test (dependsOnMethods = {"createAccount","updateAccount"})
	public void deleteAccount()
	{
		Reporter.log("Delete Account",true);
	}

}
