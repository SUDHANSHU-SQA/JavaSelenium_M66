/*TASK 1
Locate: username, password and login button using ONLY id.
TASK 2
Print entered username.
TASK 3
Login successfully using id locators.
Verify login*/

package selenium.locators03;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class TestCaseIdLocator {

	public static void main(String[] args) 
	{
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-save-password-bubble");
		option.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();

		driver.get("https://www.saucedemo.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		WebElement un = driver.findElement(By.id("user-name"));
		un.sendKeys("standard_user");
		System.out.println("The username field id locator is: " + un.getAttribute("id"));
		System.out.println("Entered user name is: " + un.getAttribute("value"));

		WebElement pwd = driver.findElement(By.id("password"));
		pwd.sendKeys("secret_sauce");
		System.out.println("The Password field id locator is: " + pwd.getAttribute("id"));
		System.out.println("Entered Password is: " + pwd.getAttribute("value"));

		WebElement login = driver.findElement(By.id("login-button"));
		login.click();

		// Verify login by checking page title or URL
		String url = driver.getCurrentUrl();
		if (url.contains("inventory.html")) {
			System.out.println("Login Successfully");

		} else {
			System.out.println("Login Failed");
		}

		driver.quit();
		 

	}

}
