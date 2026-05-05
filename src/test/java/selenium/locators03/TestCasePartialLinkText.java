//TestCase:
//	Navigate to Amazon.in
//	Click on Hellosignin
//	Click on create a free business account
//	Enter email
//	Click on get started
//	Close the browser

package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCasePartialLinkText {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("sign in")).click();
		Thread.sleep(3000);
		WebElement link = driver.findElement(By.partialLinkText("free business account"));
		String text = link.getText();
		System.out.println("Text of the link is: " + text);
		link.click();
		Thread.sleep(3000);
		driver.findElement(By.id("businessEmail-field-id")).sendKeys("sudhanshu.kumar@gmail.com");
		driver.findElement(By.id("submit-email"));
		driver.close();	

	}
}
