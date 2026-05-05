/*AssignQues: WATS to perform foll actions:
1: Open Chrome browser
2: Open Facebook
3: Open New Chrome window
4: Open Google
5: close the window*/

package selenium.basics01;

import org.openqa.selenium.chrome.ChromeDriver;

public class CloseMultipleWindow02 {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser and open facebook
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		//Launch the browser and open google
		ChromeDriver driver1 = new ChromeDriver();
		driver1.get("https://www.google.com/");
		
		//Add wait 
		Thread.sleep(3000);
		
		//Close both browser one by one
		driver.close();
		
		driver1.close();

	}
}
