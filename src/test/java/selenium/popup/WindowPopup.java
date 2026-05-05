package selenium.popup;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowPopup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.naukri.com/");
		System.out.println("Parent Window Title is: "+ driver.getTitle());
		driver.findElement(By.id("login_Layer")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Sign in with Google']")).click();
		String mainWindow = driver.getWindowHandle();
		Set<String> allWindow = driver.getWindowHandles();
		Iterator<String> itr = allWindow.iterator();
		String parentId = itr.next();
		String childId = itr.next();
		
		Thread.sleep(3000);
		driver.switchTo().window(childId);
		System.out.println("Child Window Title is: "+ driver.getTitle());
		driver.findElement(By.id("identifierId")).sendKeys("sudhanshukumar024024@gmail.com");
		driver.quit();
		
		
	}

}
