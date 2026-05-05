package selenium.datadriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		//String path1 = "./src/test/resources/New Microsoft Excel Worksheet.xlsx"; //Project Excel Path
		String path = "C:\\Users\\sudha\\Desktop\\Testing Data Sheet.xlsx"; //Desktop Path
		
		//Identify path of the excel
		FileInputStream fis = new FileInputStream(path);
		
		//Open excel sheet file
		Workbook book = WorkbookFactory.create(fis);
		
		//Open Sheet by using getSheet method by passing sheet name as argument
		Sheet s = book.getSheet("User Data");
		
		//Identify Row
		Row r = s.getRow(0);
		
		//Identify Cell
		Cell c = r.getCell(0);
		
		//get cell value
		String data = c.getStringCellValue();
		
		//Print cell value
		System.out.println(data);
		
		//Identify total number of row used in sheet 
		int rowCount = s.getLastRowNum();
			
		//Print total number of row used in a sheet
		System.out.println(rowCount);
		
		//Identify total number of cell used in row 
		int cellCount = r.getLastCellNum();
					
		//Print total number of row used in a sheet
		System.out.println(cellCount);
		fis.close();
		book.close();

	}

}
