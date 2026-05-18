/*TASK 1
Locate: username, password and login button using ONLY name.
TASK 2
Print entered username and password
print username and password field name locator
TASK 3
Login successfully using name locators.
Verify login*/


package selenium.locators03;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestCaseNameLocator {

	public static void main(String[] args) 
	{
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--incognito");
		option.addArguments("--start-maximized");
		option.addArguments("--disable-save-password-bubble");
		
		WebDriver driver = new ChromeDriver(option);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.saucedemo.com/");
		
		WebElement un = driver.findElement(By.name("user-name"));
		un.sendKeys("standard_user");
		System.out.println("The username field name locator is: " + un.getAttribute("name"));
		System.out.println("The entered username is: " + un.getAttribute("value"));
	
		WebElement pwd = driver.findElement(By.name("password"));
		pwd.sendKeys("secret_sauce");
		System.out.println("The password field name locator is: " + pwd.getAttribute("name") );
		System.out.println("The entered password is: " + pwd.getAttribute("value"));
		
		WebElement login = driver.findElement(By.name("login-button"));
		login.click();
		
		// Verify login using current URL
		String url = driver.getCurrentUrl();
		if(url.contains("inventory.html"))
		{
			System.out.println("Login Successfully");
		}
		else
		{
			System.out.println("Login Failed");
		}
		
		driver.quit();
	}

}
