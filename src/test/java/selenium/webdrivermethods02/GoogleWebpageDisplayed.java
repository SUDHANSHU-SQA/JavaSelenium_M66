//Ques: WATS to verify google webpage is displayed or not

package selenium.webdrivermethods02;

import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleWebpageDisplayed {

	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		String title = driver.getTitle();
		
		if(title.equals("Google"))
		{
			System.out.println("Google Web Page is Displayed");
		}
		else
		{
			System.out.println("Google Web Page is not Displayed");
		}
		
		driver.close();
		

	}

}
