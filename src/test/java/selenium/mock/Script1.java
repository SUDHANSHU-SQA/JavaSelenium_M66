//Write a Test Script to display default text as an o/p
//Also verify text field contains default text or not in Flipkart Application.

package selenium.mock;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script1 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[text()='✕']")).click();
		
		WebElement searchBox = driver.findElement(By.name("q"));
		
		
		String text = searchBox.getAttribute("placeholder");
		
		System.out.println("Default Text on the search field is: " + text);
		
		if(text.contains("Search for Products"))
		{
			System.out.println("Search box contains default text");
		}
		else
		{
			System.out.println("Search box doesn't contains default text");
		}
		
		driver.close();

	}
}
