//AssignQues: TestCase:
//1: Navigate to http://zomato.com
//2: Perform window scrolling using scrollBy(x,y)
//AssignQues: TestCase:
//1: Navigate to http://zomato.com
//2: Perform window scrolling using scrollTo(x,y)
//
//Syntax: 
//                 JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollTo(intx,inty)");


package selenium.scroll;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollBy_ScrollTo_Zomato {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.zomato.com/");
		
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,600)");
		Thread.sleep(3000);
		js.executeScript("window.scrollTo(0,100)");
				
	}
}
