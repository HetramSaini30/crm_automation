package apachipoi;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class code3 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
    FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\eclipse-workspace2\\selenium_project\\src\\main\\resources\\testcommandata.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("org");
		
		//Row row = sh.getRow(5);
		
	  //  Cell cell = row.getCell(0);
		
	   // String v1 = sh.getRow(1).getCell(0).getStringCellValue();
		//String v2 = sh.getRow(2).getCell(0).getStringCellValue();
	//	String v3 = sh.getRow(3).getCell(0).getStringCellValue();
	//	String v4 = sh.getRow(4).getCell(0).getStringCellValue();
	//	String v6 = sh.getRow(7).getCell(0).getStringCellValue();
		
	//	System.out.println(v6);
		
		//System.out.println(v1);
	   // System.out.println(v2);
	//	System.out.println(v3);
	//	System.out.println(v4);
		
           //args = sh.getLastRowNum();
	//System.out.println(lastRow);
		
	///	for (int i = 1; i <= lastRow; i++) {
	//		String v1 = sh.getRow(i).getCell(0).getStringCellValue();
	//		System.out.println(v1);
		//}
		
		fis.close();
	
	

	}

}
