//WATS to print every link href Attribute Property Value as an o/p in Google webpage.

package selenium.mock;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script2 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		List<WebElement> ele = driver.findElements(By.tagName("a"));
		 int size = ele.size();
		 System.out.println("Size of all the links are:" + size);
		 
		 System.out.println("Below are the href Attribute Values - ");
		
		for(WebElement av : ele)
		{
			System.out.println(av.getAttribute("href"));
		}
		
		driver.close();
		
	}

}
