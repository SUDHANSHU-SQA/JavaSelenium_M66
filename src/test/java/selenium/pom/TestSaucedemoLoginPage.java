package selenium.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestSaucedemoLoginPage {

	public static void main(String[] args) 
	{
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		SaucedemoLoginPage loginPage = new SaucedemoLoginPage(driver);
		
		loginPage.enterusername("standard_user");
        loginPage.enterpassword("secret_sauce");
        loginPage.clickLogin();

	}

}
