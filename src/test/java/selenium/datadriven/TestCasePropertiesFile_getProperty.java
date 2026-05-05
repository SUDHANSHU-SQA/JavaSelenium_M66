package selenium.datadriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestCasePropertiesFile_getProperty {

	public static void main(String[] args) throws IOException 
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/config.properties");
		Properties p = new Properties();
		p.load(fis);
		
		String url = p.getProperty("website");
		String uname = p.getProperty("username");
		String pwd = p.getProperty("password");
		String browser = p.getProperty("portal");
		
		/*
		 * if (browser == null) { throw new
		 * RuntimeException("Browser not specified in properties file"); }
		 */
		
		WebDriver driver;
		
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
		}
		else
		{
			throw new RuntimeException("Invalid browser name");
		}
		
		driver.get(url);
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("user-name")).sendKeys(uname);
		driver.findElement(By.id("password")).sendKeys(pwd);
		driver.findElement(By.id("login-button")).click();
		
		fis.close();
		
		driver.quit(); 
		
		

	}

}
