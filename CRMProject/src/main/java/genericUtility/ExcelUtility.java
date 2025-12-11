package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String toReadDataFromExcelFile(String sheetname,int rownum,int cellnum) throws EncryptedDocumentException, IOException
		 {
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\CRMTestScript.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		 String value = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
		return value;
	}
	
	public int toGetLastRowNum(String sheetname) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src\\\\test\\\\resources\\\\CRMTestScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rownum=wb.getSheet(sheetname).getLastRowNum();
		wb.close();
		return rownum;
	}
	

}
