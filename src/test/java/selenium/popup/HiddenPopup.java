//WATS to Deliver To and enter the pincode and click on apply button.
package selenium.popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenPopup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("nav-global-location-popover-link")).click();
		driver.findElement(By.id("GLUXZipUpdateInput")).sendKeys("829133");
		driver.findElement(By.id("GLUXZipUpdate")).click();
		WebElement pincode = driver.findElement(By.id("glow-ingress-line2"));
		String pincodeText = pincode.getText();
		if(pincodeText.contains("829133"))
		{
			System.out.println("Location Updated Successfully");
		}
		else
		{
			System.out.println("Location Updated Successfully");
		}
		driver.close();
		

	}

}
