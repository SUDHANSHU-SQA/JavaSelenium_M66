//AssignQuesQues3::WATS to Select any one of the AutoSuggestions option in Google Web Page.

package selenium.mock;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script3 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("APjFqb")).sendKeys("Automation");
		List<WebElement> allSugg = driver.findElements(By.xpath("//ul[@class='G43f7e']/li"));
		
		for(WebElement ele : allSugg)
		{
			String text = ele.getText();
			if(text.equalsIgnoreCase("automation testing"))
			{
				ele.click();
				break;
			}
		}
	}
}
