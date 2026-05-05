package selenium.webdrivermethods02;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckFacebookPageSource {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		//store the facebook pagesource in a variable using getPageSource method
		
		String source = driver.getPageSource();
		System.out.println("Below is the source code of facebook webpage\n" + source);
		
		driver.close();

	}

}
