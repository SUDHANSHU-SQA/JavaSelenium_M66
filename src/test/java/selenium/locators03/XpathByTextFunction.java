package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByTextFunction {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("file:///E:/QSPIDER%20ONLINE/JAVA%20SELENIUM%20BY%20ANKITHA%20B%20(M66)/HTML%20SCRIPTS/selenium-master-practice.html");
		
		Thread.sleep(4000);
		
		//Syntax: //tagname[text()='text/value']
		driver.findElement(By.xpath("//button[text()='Show Hidden Text']")).click();
		
		Thread.sleep(4000);
		
		//Syntax: //tagname[.='text/value']
		//Note - . means text()
		driver.findElement(By.xpath("//button[.='Load Data']")).click();
		
		Thread.sleep(4000);
		
		//we can combine Normal text or linkText to identify components
		driver.findElement(By.xpath("//a[text()='Visit Google']")).click();
		
		Thread.sleep(4000);
		
		driver.navigate().back();
		
		Thread.sleep(4000);
		
		//we can combine text and attribute
		//Syntax 1: tagname[text()='value' and @AN='AV']
		//driver.findElement(By.xpath("//button[text()='Login' and @id='loginBtn']")).click();
		
		//Syntax 2: tagname[text()='value' or @AN='AV']
		driver.findElement(By.xpath("//button[text()='Login' or @id='loginButton']")).click();
		
		driver.close();
		

	}

}
