//XpathByContains(): This xpath type is used to identify component using text and attribute

package selenium.locators03;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContains {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Syntax for text: //tagname[contains(text(),'value')]
		driver.findElement(By.xpath("//span[contains(text(),'Shopping')]")).click();
		
		driver.navigate().back();
		
		//Syntax for Attribute: //tagname[contains(@AN,'AV')]
		driver.findElement(By.xpath("//input[contains(@id,'subscribe-button')]")).click();
		
		WebElement text = driver.findElement(By.xpath("//div[text()='Enter valid email']"));
		String txtValue = text.getText();
		System.out.println(txtValue);
		
		

	}

}
