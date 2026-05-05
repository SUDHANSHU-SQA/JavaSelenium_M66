//AssignQues: Test Case
//1: Navigate to http://Amazon.in
//2: Click on shopping cart with the help of Returns and orders
//SYntax: 
// WebElement ref = driver.findElement(By.locator);
//                driver.findElement(RelativeLocator.with(By.tagName("")).anyRelativelocatorMethod(ref)).(action);

package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocator1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		WebElement ref = driver.findElement(By.id("nav-orders"));
		driver.findElement(RelativeLocator.with(By.id("nav-cart")).toRightOf(ref)).click();
		driver.close();
		
	}

}
