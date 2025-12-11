package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class PriorityProgram {
	
	@Test (priority= -1)
	public void createAccount()
	{
		Reporter.log("Create Account",true);
	}
	
	@Test (priority= 0)
	public void updateAccount()
	{
		Reporter.log("Update Account",true);
	}

	
	@Test (priority= 1)
	public void deleteAccount()
	{
		Reporter.log("Delete Account",true);
	}


}
