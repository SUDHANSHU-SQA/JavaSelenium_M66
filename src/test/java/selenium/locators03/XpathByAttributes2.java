//WATS to enter email and password in http://instagram.com using xpathbyAttribute 

package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttributes2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/?hl=en");
		driver.findElement(By.xpath("//input[@id='_R_32d9lplcldcpbn6b5ipamH1_']")).sendKeys("sudhanshu");
		driver.findElement(By.xpath("//input[@id='_R_33d9lplcldcpbn6b5ipamH1_']")).sendKeys("Admin");	

	}

}
