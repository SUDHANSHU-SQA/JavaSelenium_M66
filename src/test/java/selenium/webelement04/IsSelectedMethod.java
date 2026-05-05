//AssignQues: test case
//1: navigate to demowebshop
//2: click on register
//3: verify radiobutton is selected or not

package selenium.webelement04;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();
		WebElement ele1 = driver.findElement(By.xpath("//input[@id='gender-male']"));
		boolean chkselt = ele1.isSelected();
		System.out.println(chkselt);
		driver.close();
	}
}
