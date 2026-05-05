package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingTagNameLocator {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("file:///E:/QSPIDER%20ONLINE/JAVA%20SELENIUM%20BY%20ANKITHA%20B%20(M66)/HTML%20SCRIPTS/Tagname.html");
		
		driver.findElement(By.tagName("input")).sendKeys("Sudhanshu Kumar");
		
		driver.close();

	}

}
