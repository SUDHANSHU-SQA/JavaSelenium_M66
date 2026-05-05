package selenium.dropdown_listbox06;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ListBoxUsingKeysStrokes {

	public static void main(String[] args) throws AWTException {
		WebDriver driver = new ChromeDriver();

		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		
		  driver.findElement(By.partialLinkText("Books")).click(); 
		  WebElement ele = driver.findElement(By.id("products-orderby")); 
		  ele.click();
		  
		  //ele.sendKeys("Price: Low to High");
		 

		// Using Robot Class
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN); 
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER); 
		r.keyRelease(KeyEvent.VK_ENTER);
		
		driver.close();
		 

	}

}
