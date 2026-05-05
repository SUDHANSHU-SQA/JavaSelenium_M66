//WATS to enter email and password in facebook app

package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIdLocator {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Open Facebook
		driver.get("https://www.facebook.com/");
		
		//Provide some wait time
		Thread.sleep(4000);
		
		//find username and store it in a variable
		WebElement ele = driver.findElement(By.id("_R_1h6kqsqppb6amH1_"));
		
		//Enter username 
		ele.sendKeys("sudhanshu@gmail.com");
		
		//find password and store it in a variable
		WebElement ele2 = driver.findElement(By.id("_R_1hmkqsqppb6amH1_"));
		
		//Enter password
		ele2.sendKeys("sudhanshu@12345");
		
		driver.close();

	}
}
