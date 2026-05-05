//WATS to display count and text of all the auto suggestions in Amazon.in by entering the text puma

package selenium.autosuggestions05;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggAmazon {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Puma");
		Thread.sleep(3000);
		List<WebElement> allsugg = driver.findElements(By.xpath("//div[@class='left-pane-results-container']/div"));
		Thread.sleep(3000);
		System.out.println("The size of all the suggestion are: " + allsugg.size());
		System.out.println("Below are the auto suggestions of text puma:-:");
		
		for (WebElement text : allsugg) 
		{
			System.out.println(text.getText());
		}
		
		driver.close();
	}

}
