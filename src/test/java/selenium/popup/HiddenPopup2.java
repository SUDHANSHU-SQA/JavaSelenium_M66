package selenium.popup;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenPopup2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.abhibus.com/");
		driver.findElement(By.xpath("//span[text()='Login/SignUp']")).click();
		Thread.sleep(4000);
		WebElement ele = driver.findElement(By.xpath("//span[text()='Sign in with Google']"));
		Thread.sleep(4000);
		ele.click();

	}

}
