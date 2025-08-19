package SectionThree;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import com.actiTime.GenericLibrary.ExcelUtilities;

public class ReadExcelFileUtilities {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		ExcelUtilities e= new ExcelUtilities();
		String name = e.readDataFromExcelFile("Testing Data", 2, 3);
//		String namee = e.readDataFromExcelFile("Testing Data", 2, 0);
		System.out.println(name);
//		System.out.println(namee);
		
		double namee = e.readDataFromExcelNumericFile("Testing Data", 2, 0);
		System.out.println(namee);
	}

	

}
