//Ques: WATS to login facebook App using POM

package selenium.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FacebookLoginPage 
{
	//var--declaration
	private WebElement email;
	private WebElement password;
	private WebElement login;
	
	//var--initialization
	public FacebookLoginPage(WebDriver driver)
	{
		email=driver.findElement(By.id("_R_64qjbjb9pb6amH1_"));
		password=driver.findElement(By.id("_R_66qjbjb9pb6amH1_"));
		login= driver.findElement(By.xpath("//span[text()='Log in']"));
	}
	
	//var--utilization
	public void enteremail(String emailId)
	{
		email.sendKeys(emailId);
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
