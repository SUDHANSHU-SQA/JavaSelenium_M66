package selenium.webdrivermethods02;

import org.openqa.selenium.chrome.ChromeDriver;

public class DisplayTitleUrlAsOutput {

	public static void main(String[] args) throws InterruptedException {

		//Launch the browser
		ChromeDriver driver =new ChromeDriver();
		
		//Open Amazon
		driver.get("https://www.amazon.in/");
		
		//Use wait to load the browser
		Thread.sleep(8000);
		
		//Get a title of amazon
		String title = driver.getTitle();
		System.out.println("The title of the web page are: " + title);
		
		//Get a url of amazon
		String url = driver.getCurrentUrl();
		System.out.println("URL is: " + url);

		//close the browser
		driver.close();
	}
}
