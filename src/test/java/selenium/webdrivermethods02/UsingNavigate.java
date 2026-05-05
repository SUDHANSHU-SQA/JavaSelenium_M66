package selenium.webdrivermethods02;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNavigate {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		
		//Open google
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		
		//Open Facebook
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//Navigate back to google
		driver.navigate().back();
		Thread.sleep(3000);
		
		//Again navigate to facebook
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//Refresh facebook web page
		driver.navigate().refresh();
		Thread.sleep(3000);
		
		//Set the sixe of the window
		driver.manage().window().setSize(new Dimension(300,500));
		Thread.sleep(3000);
		
		//set the position of the window
		driver.manage().window().setPosition(new Point(180, 300));
		Thread.sleep(3000);
		
		//maximize the window
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		//switch to full screen
		driver.manage().window().fullscreen();
		Thread.sleep(3000);
		
		//minimize the window
		driver.manage().window().minimize();
		Thread.sleep(3000);
		
		//close the window
		driver.close();
		
		

	}

}
