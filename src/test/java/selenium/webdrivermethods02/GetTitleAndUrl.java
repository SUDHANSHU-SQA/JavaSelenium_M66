//Ques: WATS to display title and url of google webpage

package selenium.webdrivermethods02;

import org.openqa.selenium.edge.EdgeDriver;

public class GetTitleAndUrl {

	public static void main(String[] args) 
	{
		//Open Google webpage
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.google.com/");
		
		//Store the title in a variable using getTitle method.
		String title = driver.getTitle();
		System.out.println("Title of the google webpage is: " + title);
		
		//Store the url in a variable using getCurrentUrl method.
		String url = driver.getCurrentUrl();
		System.out.println("Url of the google webpage is: " + url);
		
		driver.close();
		
		
	}

}
