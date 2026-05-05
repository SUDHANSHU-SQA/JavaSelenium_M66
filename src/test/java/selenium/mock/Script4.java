//AssignQues4:TestCase
//1: Navigate to Flipkart
//2: Search for iphone
//3: Capture the autosuggestions text as an output

package selenium.mock;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script4 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[text()='✕']")).click();
		
		driver.findElement(By.name("q")).sendKeys("iphone");
		List<WebElement> sugg = driver.findElements(By.xpath("//input[@name='q']/following::ul[1]//li//a"));
		
		for(WebElement text : sugg)
		{
			String value = text.getText();
			if(value.contains("in"))
			{
				value = value.split("in")[0].trim();
			}
			System.out.println(value);
		}
		
		driver.close();
	}

}
