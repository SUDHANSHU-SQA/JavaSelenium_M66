package selenium.testNG;

import org.testng.annotations.Test;

public class Script4 
{
	@Test(invocationCount=3)
	public void CreateAccount()
	{
		System.out.println("Create Account");
	}
}
