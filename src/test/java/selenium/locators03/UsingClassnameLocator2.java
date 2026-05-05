//AssignQues: test case
//1: navigate to instagram.com
//2: Enter email name and password using classname

package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingClassnameLocator2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/?hl=en");
		Thread.sleep(3000);
		//Instagram uses dynamic class names.So using className is NOT reliable
		//driver.findElement(By.className("x1i10hfl")).sendKeys("sudhanshu.kumar@gmail.com");
		//driver.findElement(By.className("x10d0gm4")).sendKeys("Admin@12345");
		
		driver.findElement(By.name("email")).sendKeys("sudhanshu.kumar@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("Admin@12345");
		driver.close();

	}

}
