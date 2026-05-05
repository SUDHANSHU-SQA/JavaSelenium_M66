package selenium.autosuggestions05;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestionSize_Text {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
			driver.findElement(By.id("APjFqb")).sendKeys("selenium");
			Thread.sleep(3000);
			List<WebElement> allSugg = driver.findElements(By.xpath("//ul[@class='G43f7e']/li"));
			Thread.sleep(3000);
			System.out.println("The count of all the auto suggestion is: " + allSugg.size());
			System.out.println("Below are the auto suggestions of selenium:-");
			for (WebElement text : allSugg) 
			{
				System.out.println(text.getText());
			}
			driver.close();

	}
}
