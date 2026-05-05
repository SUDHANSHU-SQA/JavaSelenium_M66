package selenium.testNG;

import org.testng.annotations.Test;

public class Script3 
{
	@Test(priority=0)
	public void CreateAccount()
	{
		System.out.println("Create Account");
	}
	@Test(priority=1)
	public void EditAccount()
	{
		System.out.println("Edit Account");
	}
	@Test(priority=2)
	public void DeleteAccount()
	{
		System.out.println("Delete Account");
	}
}
