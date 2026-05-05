//AssignQues: Test Case
//1: Nvaigate to http://naukri.com
//2: click on login
//3: click on signinwith google using xpathByText 
//tagname[text()='text/value'] 

package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCaseXpathByTextFunction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.naukri.com/");
		driver.findElement(By.xpath("//a[text()='Login']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Sign in with Google']")).click();
		driver.quit();
		
	}
}
