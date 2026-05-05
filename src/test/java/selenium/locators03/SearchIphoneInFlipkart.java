//WATS to search for mobiles in flipkart app 
package selenium.locators03;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchIphoneInFlipkart {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		Thread.sleep(4000);
		
		//Open Flipkart
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(4000);
		
		//Find the search Box
		By sbx = By.className("nw1UBF");
		WebElement ele1 = driver.findElement(sbx);
		ele1.sendKeys("Mobile");
		
		//Find the search button
		By sbtn = By.className("XFwMiH");
		WebElement ele2 = driver.findElement(sbtn);
		ele2.click();
		
	}

}

//WebElement ele1 = driver.findElement(By.className("nw1UBF v1zwn25"));
//ele1.sendKeys("Mobile");
