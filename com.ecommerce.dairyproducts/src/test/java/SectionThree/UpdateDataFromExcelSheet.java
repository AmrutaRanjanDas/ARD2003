package SectionThree;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class UpdateDataFromExcelSheet {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fizz = new FileInputStream("F:\\Eclipse\\com.ecommerce.dairyproducts\\src\\test\\resources\\TestData\\TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fizz);
		wb.getSheet("Testing Data").getRow(3).getCell(3).setCellValue("married");
		FileOutputStream fozz = new FileOutputStream("F:\\Eclipse\\com.ecommerce.dairyproducts\\src\\test\\resources\\TestData\\TestData.xlsx");
		wb.write(fozz);
		wb.close();
		

	}

}
