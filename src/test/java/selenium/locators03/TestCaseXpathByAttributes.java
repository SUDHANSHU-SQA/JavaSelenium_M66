/*Ques: Test case:
1: Navigate to facebook
2: Enter Email & password using xpath by attributes*/

package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCaseXpathByAttributes {

	public static void main(String[] args) throws InterruptedException 
	{

		WebDriver driver = new ChromeDriver();
		 driver.get("https://www.facebook.com/");
		 
		 driver.findElement(By.xpath("//input[@name='email']")).sendKeys("sudhanshukumar024024@gmail.com");
		 driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("Admin");
		 
		 Thread.sleep(3000);
		 
		 driver.close();

	}

}
