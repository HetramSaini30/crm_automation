package genericUtilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excelnumricFileUtilities {
public int getNumericDataFromExcelFile(String sheetName, int rowNum, int cellNum)
		throws EncryptedDocumentException, IOException {

	FileInputStream fis2 = new FileInputStream(
			"C:\\Users\\User\\git\\A11-crm-framework\\vtiger-crm-framework-A11\\src\\test\\resources\\testScrptData.xlsx");

	Workbook wb = WorkbookFactory.create(fis2);

	Sheet sh = wb.getSheet(sheetName);

	int value = (int) sh.getRow(rowNum).getCell(cellNum).getNumericCellValue();

	return value;
}


}
