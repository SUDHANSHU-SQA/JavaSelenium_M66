package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAbsolute {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("file:///E:/QSPIDER%20ONLINE/JAVA%20SELENIUM%20BY%20ANKITHA%20B%20(M66)/HTML%20SCRIPTS/Classname.html");
		
		//Note: "/" --> used to navigate from parent to immediate child
		driver.findElement(By.xpath("/html/body/input[1]")).sendKeys("Sudhanshu");
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("Kumar");
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("sudhanshukumar024024@gmail.com");
		driver.findElement(By.xpath("/html/body/input[4]")).sendKeys("Admin");
		
		Thread.sleep(3000);
		
		driver.close();

	}

}
