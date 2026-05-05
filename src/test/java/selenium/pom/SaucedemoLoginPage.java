//WATS to login http://saucedemo.com using POM 

package selenium.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SaucedemoLoginPage 
{
		//var--declaration
		private WebElement username;
		private WebElement password;
		private WebElement login;
		
		//var--initialization
		public SaucedemoLoginPage(WebDriver driver)
		{
			username=driver.findElement(By.id("user-name"));
			password=driver.findElement(By.id("password"));
			login= driver.findElement(By.id("login-button"));
		}
		
		//var--utilization
		public void enterusername(String name)
		{
			username.sendKeys(name);
		}
		public void enterpassword(String pwd)
		{
			password.sendKeys(pwd);
		}
		public void clickLogin()
		{
			login.click();
		}
}
