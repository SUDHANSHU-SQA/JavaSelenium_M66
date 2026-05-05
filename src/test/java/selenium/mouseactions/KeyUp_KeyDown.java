//WATS to perform keyUp and keyDown() in saucedemo username field

package selenium.mouseactions;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyUp_KeyDown {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Actions a = new Actions(driver);
		WebElement uname = driver.findElement(By.id("user-name"));
		a.click(uname).keyDown(Keys.SHIFT).sendKeys("hello").keyUp(Keys.SHIFT).sendKeys("world").perform();
		driver.close();
		
	}

}
