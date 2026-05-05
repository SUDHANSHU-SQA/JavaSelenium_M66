package selenium.webdrivermethods02;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingPageSource {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.myntra.com/");

		
		String url = driver.getCurrentUrl();
		System.out.println("Url is:" + url);
		
		String title = driver.getTitle();
		System.out.println("Title of the page is: " + title);
		
		String source = driver.getPageSource();
		System.out.println("Source of webpage is: " + source);
		
		
		driver.close();

	}

}
