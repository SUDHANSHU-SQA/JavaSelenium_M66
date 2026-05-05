//AssignQues: test case
//1: navigate to instagram
//2: verify login button is enabled or disabled

package selenium.webelement04;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnableDisableMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/?hl=en");
		WebElement ele1 = driver.findElement(By.xpath("//span[text()='Log in']"));
		boolean chkenbl = ele1.isEnabled();
		System.out.println(chkenbl);
		driver.close();
		

	}

}
