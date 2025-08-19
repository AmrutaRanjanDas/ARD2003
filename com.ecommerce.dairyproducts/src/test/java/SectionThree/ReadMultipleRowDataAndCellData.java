package SectionThree;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleRowDataAndCellData {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		//TO GET MULTIPLE ROW DATA
//		FileInputStream fis = new FileInputStream("F:\\Eclipse\\com.ecommerce.dairyproducts\\src\\test\\resources\\TestData\\TestData.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		int count = wb.getSheet("Testing Data").getLastRowNum();
//		for(int i=0; i<count; i++) {
//			String Data = wb.getSheet("Testing Data").getRow(i+1).getCell(1).getStringCellValue();
//			System.out.println(Data);
//		}
		
		FileInputStream fis = new FileInputStream("F:\\\\Eclipse\\\\com.ecommerce.dairyproducts\\\\src\\\\test\\\\resources\\\\TestData\\\\TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int count = wb.getSheet("Testing Data").getRow(1).getLastCellNum();
		for(int i=1; i<count; i++) {
			String Data = wb.getSheet("Testing Data").getRow(2).getCell(i).getStringCellValue();
			System.out.println(Data);
		}

	}

}
