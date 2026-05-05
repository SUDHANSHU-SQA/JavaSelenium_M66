/*Ques: WATS to perform foll. actions:
1: Open Edge Browser
2: Open Google App
3: Open New window
4: Open Facebook App in New window
5: Close the window*/


package selenium.basics01;

import org.openqa.selenium.edge.EdgeDriver;

public class CloseMultipleWindow01 {

	public static void main(String[] args) 
	{
		EdgeDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		EdgeDriver driver1 = new EdgeDriver();
		driver1.get("https://www.facebook.com/");
		
		
		driver.close(); 
		driver1.close();
		 

	}

}
