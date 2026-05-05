package selenium.webdrivermethods02;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToMethod {

	public static void main(String[] args) 
	{
		
			WebDriver driver = new ChromeDriver();
			
			driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			
			System.out.println(driver.getTitle());
			
			String ParentWindowId = driver.getWindowHandle();
			System.out.println("Parent Window Id is: " + ParentWindowId);
			
			driver.manage().window().maximize();
			
			driver.findElement(By.id("newWindowBtn")).click();
			
			Set<String> ParentChildWindowId = driver.getWindowHandles();
			System.out.println("Parent and Child Windows Ids are: " + ParentChildWindowId);

			for (String win : ParentChildWindowId) 
			{
				 if (!win.equals(ParentWindowId))
				 {
				        driver.switchTo().window(win);
				        System.out.println(win);
				 }
				 
			}
			
			
			System.out.println(driver.getTitle());


			driver.quit();

		

	}

}
