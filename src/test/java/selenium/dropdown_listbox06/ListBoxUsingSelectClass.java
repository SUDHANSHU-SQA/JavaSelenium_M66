package selenium.dropdown_listbox06;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ListBoxUsingSelectClass {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.partialLinkText("Books")).click();
		
		WebElement list = driver.findElement(By.id("products-orderby"));
		
		Select s = new Select(list);
		System.out.println(s.isMultiple());
		List<WebElement> options = s.getOptions();
		for(WebElement o : options)
		{
			System.out.println(o.getText());
		}
		
		
		
		//s.selectByIndex(1);
		//s.selectByVisibleText("Price: High to Low");
		s.selectByContainsVisibleText("Low to");
		
		driver.close();
		

	}

}
