//AssignQues: Test Case 
//1: Navigate to demowebshop (https://demowebshop.tricentis.com/) 
//2: click on Books 
//3: verify (Sort By)listbox is  Multiselectable or not

package selenium.webelement04;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script_12march_01 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.partialLinkText("Books")).click();
		WebElement sortByLtBx = driver.findElement(By.id("products-orderby"));
		

	}

}
