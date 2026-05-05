package selenium.webdrivermethods02;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAllManageMethod {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
//		
//		//Provide some wait
//		Thread.sleep(3000);
//		
//		//Maximize the browser
//		driver.manage().window().maximize();
//		
//		//Provide some wait
//		Thread.sleep(3000);
//		
//		//Open Amazon
//		driver.get("https://www.amazon.in/");
//		
//		//Provide some wait
//		Thread.sleep(3000);
//		
//		//Minimize the browser
//		driver.manage().window().minimize();
//		
//		//Provide some wait
//		Thread.sleep(3000);
//		
//		//Change the browser view to full screen
//		driver.manage().window().fullscreen();
		
		//Open Amazon
		driver.get("https://www.amazon.in/");
		
		
		//Before maximizing get the size of browser and print height and width
		Dimension size = driver.manage().window().getSize();
		System.out.println("size of the browser is: " + size);
		System.out.println("Height of the browser is: " + size.getHeight());
		System.out.println("Width of the browser is: " + size.getWidth());
		
		//Provide some wait
		Thread.sleep(3000);
		
		//Now maximize the browser
		driver.manage().window().maximize();
		
		//After maximizing get the size of browser and print height and width
		System.out.println("size of the browser after maximize: " + driver.manage().window().getSize());
		System.out.println("Height of the browser after maximize: " + driver.manage().window().getSize().getHeight());
		System.out.println("Width of the browser after maximize: " + driver.manage().window().getSize().getWidth());
		
		//Provide some wait
		Thread.sleep(3000);
				
		//Manually setting the size of browser
		driver.manage().window().setSize(new Dimension (300,300));
		
		//Get the current position of the browser
		Point position = driver.manage().window().getPosition();
		System.out.println("Current position of the browser is: " + position);
		System.out.println("X coordinate position is: " + position.getX());
		System.out.println("Y coordinate position is: " + position.getY());
		
		//Provide some wait
		Thread.sleep(3000);
		
		//Manually setting the position of a browser
		driver.manage().window().setPosition(new Point(300,300));
		
		//Provide some wait
		Thread.sleep(3000);
		
		//close the browser
		driver.close();
		
	}
}
