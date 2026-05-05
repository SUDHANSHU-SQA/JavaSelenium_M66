package selenium.webdrivermethods02;

import org.openqa.selenium.chrome.ChromeDriver;

public class CheckFacebookWebpageDisplayed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Launch the browser
		ChromeDriver driver = new ChromeDriver();
		
		//Open Facebook using get
		//driver.get("https://www.facebook.com/");
		
		//open facebook using navigate to
		driver.navigate().to("https://www.facebook.com/");
		
		//Get title of facebook
		String title = driver.getTitle();
		
		//Apply condition to check web page is displayed or not using equals method
		//equals method means: Compares two strings for exact match but case sensitive
		if (title.equals("Facebook"))   
		{
			System.out.println("Facebook webpage displayed");
		}
		else
		{
			System.out.println("Facebook webpage not displayed");
		}
		
		//Apply condition to check web page is displayed or not using contains method
		//contains method means: Checks if one string contains another substring but case sensitive
		if (title.contains("Facebook"))   
		{
			System.out.println("Facebook webpage displayed");
		}
		else
		{
			System.out.println("Facebook webpage not displayed");
		}
		
		//Apply condition to check web page is displayed or not using equalsIgnoreCase method
		//equalsIgnoreCase method means: Compares two strings for exact match ignoring case
		if (title.equalsIgnoreCase("Facebook"))   
		{
			System.out.println("Facebook webpage displayed");
		}
		else
		{
			System.out.println("Facebook webpage not displayed");
		}
		
		
		//Close the browser
		driver.close();
	
	}
}
