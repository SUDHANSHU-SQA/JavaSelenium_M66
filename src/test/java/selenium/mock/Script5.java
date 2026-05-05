//AssignmentQues5:Test case
//1: Navigate to demowebshop
//2: click on book
//3: display Selected Option (Sort By) as an o/p in SingleSelectable Listbox 

package selenium.mock;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script5 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.partialLinkText("Books")).click();
		
		WebElement ele = driver.findElement(By.xpath("//select[@id='products-orderby']/option[1]"));
		
		System.out.println(ele.getText());
		
		driver.close();

	}
}
