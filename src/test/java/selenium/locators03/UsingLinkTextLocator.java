package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingLinkTextLocator {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement link = driver.findElement(By.linkText("Register"));
		String text = link.getText();
		System.out.println("The text of the link is: " + text);
		link.click();
		driver.close();
		
		

	}

}
