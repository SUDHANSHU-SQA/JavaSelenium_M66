// WATS to search for iphones in http://Amazon.in

package selenium.locators03;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchIphoneInAmazon {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver =new ChromeDriver();
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Open Amazon 
		driver.get("https://www.amazon.in/");
		
		//Provide some wait time
		Thread.sleep(4000);
		
		//Find searchbox and store it in a variable
		WebElement ele = driver.findElement(By.id("twotabsearchtextbox"));
		
		//Enter the search value in a search box
		ele.sendKeys("iPhone");
		
		//Find search icon and store it in a variable
		WebElement ele1 = driver.findElement(By.id("nav-search-submit-button"));
		
		//Click on search icon
		ele1.click();
		
		
		
		

	}

}
