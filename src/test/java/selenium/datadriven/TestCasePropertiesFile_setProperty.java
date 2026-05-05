package selenium.datadriven;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class TestCasePropertiesFile_setProperty {

	public static void main(String[] args) throws IOException 
	{
		Properties p = new Properties();
		p.setProperty("url", "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		p.setProperty("Username", "Admin");
		p.setProperty("Password", "admin123");
		
		FileOutputStream fos = new FileOutputStream("./src/test/resources/orangehrm.properties");
		
		p.store(fos, "orangehrm");
		fos.close();

	}

}
