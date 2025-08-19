package com.actiTime.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * @author Amruta Ranjan Das
 * this class is a generic class which is used read and update data from excel.
 */
public class ExcelUtilities {
/**
 * this method is a generic method which is read the data from excel file.
 * @param sheet
 * @param row
 * @param cell
 * @return
 * @throws EncryptedDocumentException
 * @throws IOException
 */
		 public String readDataFromExcelFile(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
			 FileInputStream fizz = new FileInputStream("F:\\Eclipse\\com.ecommerce.dairyproducts\\src\\test\\resources\\TestData\\TestData.xlsx");
			 Workbook wb = WorkbookFactory.create(fizz);
			 String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
			 return data;
		 }
		 public double readDataFromExcelNumericFile(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
			 FileInputStream fizz = new FileInputStream("F:\\Eclipse\\com.ecommerce.dairyproducts\\src\\test\\resources\\TestData\\TestData.xlsx");
			 Workbook wb = WorkbookFactory.create(fizz);
			 double data = wb.getSheet(sheet).getRow(row).getCell(cell).getNumericCellValue();
			 return data;
		 }
		 
		 
}
