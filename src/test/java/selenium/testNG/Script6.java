package selenium.testNG;

import org.testng.annotations.Test;

public class Script6 
{
	@Test(dependsOnGroups = "sample")
	public void Test1()
	{
		System.out.println("Test 1");
	}
	@Test(groups="sample")
	public void Test2()
	{
		System.out.println("Test 2");
	}
	@Test(groups="sample")
	public void Test3()
	{
		System.out.println("Test 3");
	}
	@Test(groups="sample")
	public void Test4()
	{
		System.out.println("Test 4");
	}
	@Test(groups="sample")
	public void Test5()
	{
		System.out.println("Test 5");
	}
}
