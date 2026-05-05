package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingClassnameLocator1 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("file:///E:/QSPIDER%20ONLINE/JAVA%20SELENIUM%20BY%20ANKITHA%20B%20(M66)/HTML%20SCRIPTS/Classname.html");
		
		driver.findElement(By.id("name")).sendKeys("Sudhanshu");
		driver.findElement(By.className("last")).sendKeys("Kumar");
		driver.findElement(By.id("email")).sendKeys("sudhanshukumar024024@gmail.com");
		driver.findElement(By.className("pass")).sendKeys("Admin@12345");
		driver.close();
		

	}

}
