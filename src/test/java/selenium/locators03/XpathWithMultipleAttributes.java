package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathWithMultipleAttributes {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		
		//Syntax: //tagname[@AttirbuteName='AttributeValue' and @AttirbuteName='AttributeValue']
		driver.findElement(By.xpath("//input[@id='_R_64qjbjb9pb6amH1_' and @name='email']")).sendKeys("sudhanshu@gmail.com");
		//Syntax: //tagname[@AttirbuteName='AttributeValue' OR @AttirbuteName='AttributeValue']
		driver.findElement(By.xpath("//input[@type='password' or @name='password']")).sendKeys("Admin");
		
		Thread.sleep(3000);
		
		driver.close();

	}

}
