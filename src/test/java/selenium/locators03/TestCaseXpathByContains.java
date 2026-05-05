//AssignQues: Test Case
//1: navigatge to demowebshop
//2: click on Log In Link
//3: Click on Login Button
//4: display error msg as an output using xpathBycontains
//Syntax: 
//For text: //tagname[contains(text(),'value')]

package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCaseXpathByContains {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[contains(text(),'Log in')]")).click();
		driver.findElement(By.xpath("//input[contains(@value,'Log in')]")).click();
		String str = driver.findElement(By.xpath("//span[contains(text(),'Login was unsuccessful')]")).getText();
		System.out.println(str);
		driver.close();
		
	}
}
