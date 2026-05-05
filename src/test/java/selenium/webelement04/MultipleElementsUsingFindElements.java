//AssignmentQues: WATS to display text and total number of link displayed in google web page

package selenium.webelement04;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElementsUsingFindElements {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
//		WebElement ele = driver.findElement(By.xpath("//a[text()='Gmail']"));
//		System.out.println(ele.getText());
		
		List<WebElement> totalEle = driver.findElements(By.tagName("a"));
		System.out.println("Total Links: " + totalEle.size());
//		for(WebElement ele : totalEle)
//		{
//			System.out.println(ele.getText() + ":" + ele.getAttribute("href"));
//		}
		
		for(WebElement ele : totalEle)
		{
		    String text = ele.getText();
		    String url = ele.getAttribute("href");

		    if(!text.isEmpty() && url != null)
		    {
		        System.out.println(text + " : " + url);
		    }
		}
		driver.close();
		

	}
}
