package selenium.webdrivermethods02;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandleMethod {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		 driver.get("https://www.naukri.com/");
		 
		 //It is used to get the windowID/session iD of a webpage where driver control is present(parent window)
		String parentWindow = driver.getWindowHandle();
		System.out.println("Parent Window Id is: " + parentWindow);
		
		driver.close();

	}

}
