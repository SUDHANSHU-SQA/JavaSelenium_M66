//AssignQues6: test case:
//1: Navigate to https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_prompt
//2: click on "Try it" button
//3: handle prompt popup

package selenium.mock;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script6 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_prompt");
		driver.switchTo().frame("iframeResult");
		
		driver.findElement(By.xpath("//button[text()='Try it']")).click();
		
		Alert alert = driver.switchTo().alert();
		alert.sendKeys("Sudhanshu Kumar");
		alert.accept();
		
		WebElement text = driver.findElement(By.id("demo"));
		
		String result = text.getText();
		System.out.println(result);
		driver.close();
		
		

	}

}
