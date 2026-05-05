package selenium.autosuggestions05;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.naukri.com/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//span[text()='Got it']")).click();
		
		driver.findElement(By.xpath("//input[contains(@placeholder,'Enter skills')]")).sendKeys("Automation Tester");
		
		List<WebElement> allSugg = driver.findElements(By.xpath("//ul[@class='layer-wrap']/li"));
		
		System.out.println("The size of all the suggestions are: " + allSugg.size());
		
		for(WebElement text : allSugg)
		{
			System.out.println(text.getText());
		}

	}

}
