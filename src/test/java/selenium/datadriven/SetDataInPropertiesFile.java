package selenium.datadriven;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class SetDataInPropertiesFile {

	public static void main(String[] args) throws IOException 
	{
		Properties p = new Properties();
		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
        p.load(fis);
        fis.close();
		
		p.setProperty("firstName", "Sudhanshu ");
		p.setProperty("lastName", "Kumar");
		p.setProperty("email", "sudhanshukumar024024@gmail.com");
		
		FileOutputStream fos = new FileOutputStream("./src/test/resources/commondata.properties");
		
		p.store(fos, "Updated Data");
		fos.close();


	}

}
