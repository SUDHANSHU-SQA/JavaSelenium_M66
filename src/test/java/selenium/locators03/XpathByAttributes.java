//Test case:(xpathByAttribute) syntax: //tagname[@AttirbuteName='AttributeValue']
//
//1: Navigate to http://saucedemo.com
//2: Enter Username & password
//3: click on login button
package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttributes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
		//Syntax: //tagname[@AttirbuteName='AttributeValue']
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("secret_sauce");
		//Syntax: //*[@AttributeName='AttirbuteValue']
		//Note- * --> any html tag
		driver.findElement(By.xpath("//*[@id='login-button']")).click();
		Thread.sleep(4000);
		driver.close();
		
	}
}
