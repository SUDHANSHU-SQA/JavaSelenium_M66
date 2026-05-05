package selenium.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestFacebookLoginPage {

	public static void main(String[] args) 
	{
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		FacebookLoginPage loginPage = new FacebookLoginPage(driver);
		
		loginPage.enteremail("test@gmail.com");
        loginPage.enterpassword("123456");
        loginPage.clickLogin();

	}

}
