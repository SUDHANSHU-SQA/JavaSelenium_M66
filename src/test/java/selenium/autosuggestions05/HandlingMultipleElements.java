package selenium.autosuggestions05;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleElements {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("file:///E:/QSPIDER%20ONLINE/JAVA%20SELENIUM%20BY%20ANKITHA%20B%20(M66)/HTML%20SCRIPTS/selenium-master-practice.html");
		
		List<WebElement> allElement = driver.findElements(By.tagName("button"));
		
		for(WebElement text: allElement)
		{
			System.out.println(text.getText());
		}
		
		driver.close();

	}

}
