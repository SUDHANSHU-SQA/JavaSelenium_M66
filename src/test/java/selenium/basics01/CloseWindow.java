/*AssignQues: WATS to perform foll actions:
1: Open Browser
2: Open facebook App
3: Open google App in same window
4: Close browser*/

package selenium.basics01;

import org.openqa.selenium.chrome.ChromeDriver;

public class CloseWindow {

	public static void main(String[] args) {
		
		//Launch the browser
		ChromeDriver driver = new ChromeDriver();
		
		//Open Facebook and google in same browser
		driver.get("https://www.facebook.com/");
		driver.get("https://www.google.com/");
		
		//close the browser
		driver.close();

	}
}
