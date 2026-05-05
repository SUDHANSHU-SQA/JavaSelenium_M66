package selenium.datadriven;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataInExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		
		String path = "C:\\Users\\sudha\\Desktop\\Testing Data Sheet.xlsx";
		
		FileInputStream fis = new FileInputStream(path);
		
		Workbook book = WorkbookFactory.create(fis);
		
		//To Create a new sheet with handling (Sheet already present or not)
		Sheet chkSheet = book.getSheet("Login Data");
		
		if(chkSheet == null)
		{
			chkSheet = book.createSheet("Login Data");
			System.out.println("New Sheet " + chkSheet.getSheetName() + " Created Successfully");
		}
		else
		{
			System.out.println("Sheet Already Exist");
		}
		
		
		//Create Row with handling
		Sheet s = book.getSheet("User Data");
		
		Row r = s.getRow(3);
		//Handle Null Row
		if (r == null) 
		{
            r = s.createRow(3);
        }
		
		//Create Cell with handling
		Cell c = r.getCell(0);
		//Handle Null Cell
		if (c == null) 
		{
            c = r.createCell(0);
        }
		
		//Setting cell value
		c.setCellValue("Ankit");
		fis.close();
		
		FileOutputStream fos = new FileOutputStream(path);
		
		book.write(fos);
		
		fos.close();
		book.close();
		
		System.out.println("Data Entered Successfully");
		
	}
}
