package selenium.testNG;

import org.testng.annotations.Test;

public class Script5 
{
	@Test
	public void Contact()
	{
		System.out.println("Contact Added");
	}
	
	@Test(dependsOnMethods = "Contact")
	public void Chat()
	{
		System.out.println("Chat");
	}
}
