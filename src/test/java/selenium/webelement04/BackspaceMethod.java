//AssignQues: 
//	Test case 1: Naviagte to facebook 
//	2: click on create new account 
//	3: enter firstname and clear it using BACKSPACE key


package selenium.webelement04;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BackspaceMethod {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		 WebElement ele1 = driver.findElement(By.xpath("//input[@id='_R_1cl2p4jikacppb6amH1_']"));
		 ele1.sendKeys("Sudhanshu");
		 ele1.sendKeys(Keys.CONTROL + "a");
		 ele1.sendKeys(Keys.BACK_SPACE);
		
	}
}
