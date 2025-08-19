package SectionThree;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fizz = new FileInputStream("F:\\Eclipse\\com.ecommerce.dairyproducts\\src\\test\\resources\\TestData\\TestData.xlsx");
		Workbook wbf = WorkbookFactory.create(fizz);
		Sheet sh = wbf.getSheet("Testing Data");
		Row ro = sh.getRow(2); 
		Cell ce = ro.getCell(2);
		String data = ce.getStringCellValue();
		System.out.println(data);
	}

}
