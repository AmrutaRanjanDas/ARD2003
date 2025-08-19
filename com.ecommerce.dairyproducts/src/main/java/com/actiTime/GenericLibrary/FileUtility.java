package com.actiTime.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
/**
 * @author Amruta Ranjan Das
 * this class is a generic class which is having generic methods.
 */

public class FileUtility {
/**
 * this method is a generic method used to read data from property file.
 * @param key
 * @return
 * @throws IOException
 */
	
	public String readDataFromPropertyFile(String key) throws IOException {
		FileInputStream fizz = new FileInputStream("F:\\Eclipse\\com.ecommerce.dairyproducts\\src\\test\\resources\\TestData\\CD.property");
		Properties p = new Properties();
		p.load(fizz);
		String data = p.getProperty(key);
		return data;
		
	}

}
