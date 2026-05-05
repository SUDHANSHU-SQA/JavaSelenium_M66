package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelectorLocator2 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
		//shortcut for id--->#
		//htmltag#AttributeValue
		driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		//#AttributeValue
		driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
		
		//shortcut for classname--> .
		//htmltag.AttributeValue
		driver.findElement(By.cssSelector("input.submit-button")).click();
		//.AttributeValue
		driver.findElement(By.cssSelector(".inventory_item_name ")).click();
		
		driver.close();
		

	}

}
