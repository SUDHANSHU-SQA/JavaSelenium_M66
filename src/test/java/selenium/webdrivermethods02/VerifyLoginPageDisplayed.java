package selenium.webdrivermethods02;

import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyLoginPageDisplayed {

	public static void main(String[] args) {
		
		//Launch the browser
		ChromeDriver driver = new ChromeDriver();
		
		//Open OrangeHRM
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//Get Page Title
		String title = driver.getTitle();
		
		//Print the title of OrangeHRM
		System.out.println("The page title is: " + title);
		
		//Apply condition to check OrangeHRM login page is displayed or not using contains
		if (title.contains("HRM"))   
		{
			System.out.println("OrangeHRM login page is displayed");
		}
		else
		{
			System.out.println("OrangeHRM login page not displayed");
		}
		
		//Close the browser
		driver.close();

	}

}
