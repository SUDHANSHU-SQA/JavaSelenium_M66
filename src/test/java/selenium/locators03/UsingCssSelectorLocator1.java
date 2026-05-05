/*Syntax1: By.cssSelector("expression");
Expression means: htmltag[AttributeName='AttrributeValue']
Examp: By.cssSeelctor("input[id='user']")

Syntax2: By.cssSeelctor("expression")
Expression means: [AttributeName='AttirbuteValue']
Examp: By.cssSelector("[id='user']")*/

package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelectorLocator1 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("file:///E:/QSPIDER%20ONLINE/JAVA%20SELENIUM%20BY%20ANKITHA%20B%20(M66)/HTML%20SCRIPTS/CssSelector.html");
		
		//Using syntax 1: htmltag[AttributeName='AttrributeValue']
		driver.findElement(By.cssSelector("input[type='text']")).sendKeys("Sudhanshu Kumar");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Admin");
		
		//using syntax 2: [AttributeName='AttirbuteValue']
		driver.findElement(By.cssSelector("[type='checkbox']")).click();
		driver.findElement(By.cssSelector("input[value='login']")).click();
		
		driver.close();
		

	}

}
