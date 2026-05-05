package selenium.mock;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script7 {

	public static void main(String[] args) throws InterruptedException 
	{
		

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://www.prokabaddi.com/standings");
	      
	        Thread.sleep(6000);
	        driver.findElement(By.id("onetrust-accept-btn-handler")).click();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        String played = driver.findElement(By.xpath("(//p[text()='Puneri Paltan']/ancestor::div[contains(@class,'row')]//div)[3]")).getText();
	        String won = driver.findElement(By.xpath("(//p[text()='Puneri Paltan']/ancestor::div[contains(@class,'row')]//div)[4]")).getText();
	        String lost = driver.findElement(By.xpath("(//p[text()='Puneri Paltan']/ancestor::div[contains(@class,'row')]//div)[5]")).getText();
	        String points = driver.findElement(By.xpath("(//p[text()='Puneri Paltan']/ancestor::div[contains(@class,'row')]//div)[last()]")).getText();

	        System.out.println("Team: Puneri Paltan");
	        System.out.println("P: " + played);
	        System.out.println("W: " + won);
	        System.out.println("L: " + lost);
	        System.out.println("Pts: " + points);

	        driver.quit();

	            driver.quit();
	    }
	}


