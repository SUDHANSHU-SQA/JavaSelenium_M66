package selenium.webdrivermethods02;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandlesMethod {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.naukri.com/nlogin/login");
		//It is used to get all the window ID of the webpage that are opened by selenium (parent + child)
		//Return type: set<String>
		
		driver.findElement(By.xpath("//span[text()='Sign in with Google']")).click();
		
		Set<String> allWindowsId = driver.getWindowHandles();
		System.out.println("All windows id are: " + allWindowsId);
		
		System.out.println(driver.getTitle());
		 driver.close();

	}

}
