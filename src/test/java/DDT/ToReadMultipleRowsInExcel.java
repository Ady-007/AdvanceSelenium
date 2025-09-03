package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToReadMultipleRowsInExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		FileInputStream Fis = new FileInputStream("C:\\Users\\51010343\\eclipse-workspace_Advance_Final\\NinzaCRMFinal\\Testdata\\Advance1_Final.xlsx");
		Workbook wb = WorkbookFactory.create(Fis);
		Sheet sh = wb.getSheet("Mobile");
		int rowcount = sh.getLastRowNum();
		
		for (int i=1;i < rowcount;i++) {
			
			Row r = sh.getRow(i);
			
			String prodCat = r.getCell(0).getStringCellValue();
			String prodname = r.getCell(1).getStringCellValue();
			System.out.println(prodCat+"==="+prodname);
			
		}

	}

}
