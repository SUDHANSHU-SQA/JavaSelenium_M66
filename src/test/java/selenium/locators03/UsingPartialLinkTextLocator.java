package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingPartialLinkTextLocator {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement link = driver.findElement(By.partialLinkText("Shopping"));
		String text = link.getText();
		System.out.println("Text of the link is: " + text);
		
		link.click();
		
		driver.close();
		

	}

}
