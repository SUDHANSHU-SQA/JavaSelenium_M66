//AssignQues: Write same script for facebook App using all manage methods

package selenium.webdrivermethods02;

import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAllManageMethodInFacebook {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.facebook.com/");
		
		driver.manage().deleteAllCookies();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		Dimension size = driver.manage().window().getSize();
		System.out.println("Size of the window is: " + size);
		int height = driver.manage().window().getSize().getHeight();
		System.out.println("Height of the window is: " + height);
		int width = driver.manage().window().getSize().getWidth();
		System.out.println("Width of the window is: " + width);
		
		
		driver.manage().window().setSize(new Dimension(1200, 600));
		
		Point position = driver.manage().window().getPosition();
		System.out.println("Position of the window is: " + position);
		int xCordinate = driver.manage().window().getPosition().getX();
		System.out.println("X cordinate position of the window is: " + xCordinate);
		int yCordinate = driver.manage().window().getPosition().getY();
		System.out.println("Y cordinate position of the window is: " + yCordinate);
		
		driver.manage().window().setPosition(new Point(500, 600));
		
		
		driver.manage().window().fullscreen();
		driver.manage().window().minimize();
		driver.close();
		
		
	}

}
