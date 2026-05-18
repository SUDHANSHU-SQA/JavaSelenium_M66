/*TASK 1
Locate: username, password and login button using ONLY classname.
TASK 2
Print entered username and password
print username and password field classname locator
TASK 3
Login successfully using classname locators.
Verify login*/

package selenium.locators03;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestCaseClassnameLocator 
{

	public static void main(String[] args) 
	{
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--incognito");
		option.addArguments("--start-maximized");
		option.addArguments("--disable-save-password-bubble");
		
		WebDriver driver = new ChromeDriver(option);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.saucedemo.com/");
		
		WebElement un = driver.findElement(By.className("input_error"));
		un.sendKeys("standard_user");
		System.out.println("The username field classname locator is: " + un.getAttribute("class"));
		System.out.println("The entered username is: " + un.getAttribute("value"));

		WebElement pwd = driver.findElement(By.id("password"));
		pwd.sendKeys("secret_sauce");
		System.out.println("The password field classname locator is: " + pwd.getAttribute("class"));
		System.out.println("The entered password is: " + pwd.getAttribute("value"));
		
		WebElement login = driver.findElement(By.className("submit-button"));
		login.click();
		
		//Verify login using cart icon
		WebElement cartIcon = driver.findElement(By.className("shopping_cart_link"));
		boolean visible = cartIcon.isDisplayed();
		if(visible)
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
