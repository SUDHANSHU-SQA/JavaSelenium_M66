/*TASK - 
Open: https://demo.nopcommerce.com/
Click these links using ONLY linkText():
Register
Log in
Shopping cart

After clicking Log in, Print: current URL, current title

Verify:login page opened successfully using URL OR page heading.

Navigate back.
Click: Register again using linkText().*/

package selenium.locators03;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestCaseLinkTextLocator 
{

	public static void main(String[] args) 
	{
		ChromeOptions option = new ChromeOptions();

		option.addArguments("--incognito");
		option.addArguments("--start-maximized");
		option.addArguments("--disable-blink-features=AutomationControlled");

		option.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
		
		WebDriver driver = new ChromeDriver(option);
		//driver.manage().window().maximize();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		List<WebElement> allLink = driver.findElements(By.tagName("a"));
		System.out.println("Total links are: " + allLink.size());
		
		for (WebElement link : allLink) 
		{
			String text = link.getText();
			System.out.println(text);
		}
		
		
		  WebElement link1 = driver.findElement(By.linkText("Register"));
		  link1.click();
		  
		  driver.navigate().back();
		  
		  WebElement link2 = driver.findElement(By.linkText("Log in")); link2.click();
		  
		  String url=driver.getCurrentUrl();
		  System.out.println("After clicked on login, the current url is: " + url);
		  
		  String title = driver.getTitle();
		  System.out.println("After clicked on login, the current page title is:" +
		  title);
		  
		  if(title.contains("Login")) {
		  System.out.println("Login Page open successfully"); } else {
		  System.out.println("Login Page not open"); }
		  
		  driver.navigate().back(); WebElement link3 =
		  driver.findElement(By.linkText("Shopping cart (0)")); link3.click();
		  
		  driver.navigate().back();
		  driver.findElement(By.linkText("Register")).click();
		  
		  driver.quit();
		 

	}

}
