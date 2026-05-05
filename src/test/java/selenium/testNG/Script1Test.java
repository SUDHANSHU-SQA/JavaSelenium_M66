package selenium.testNG;

import org.slf4j.helpers.Reporter;
import org.testng.annotations.Test;

public class Script1Test 
{
	@Test
	public void test1()
	{
		//System.out.println("Hii");
		//org.testng.Reporter.log("Hello");
		org.testng.Reporter.log("bye",true);
	}
	

}
