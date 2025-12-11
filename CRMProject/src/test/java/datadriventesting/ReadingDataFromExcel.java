package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\Book1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sample");
		Row r = sh.getRow(1);
		Cell c = r.getCell(1);
		String value = c.getStringCellValue();
		System.out.println(value);
		
		//if we want to print numeric value from excel it will print in double format so 
		//we have to convert that number in string in excel as '5 and enter so it will print in interger format
		String numerical = sh.getRow(1).getCell(2).getStringCellValue();
		System.out.println(numerical);
	}

}
