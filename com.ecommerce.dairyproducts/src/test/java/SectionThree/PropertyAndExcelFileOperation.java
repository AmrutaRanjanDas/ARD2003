package SectionThree;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.actiTime.GenericLibrary.FileUtility;



public class PropertyAndExcelFileOperation {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();

		FileUtility f = new FileUtility();
		String URL = f.readDataFromPropertyFile("url");
		driver.get(URL);
		Thread.sleep(5000);
		String user = f.readDataFromPropertyFile("username");
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(user);
		Thread.sleep(5000);
		String pass = f.readDataFromPropertyFile("password");
		driver.findElement(By.xpath("//input[@name='pwd']")).sendKeys(pass);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[text()='Tasks']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[@class='addNewButton']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[text()='New Customer']")).click();
		Thread.sleep(5000);
		FileInputStream fizz = new FileInputStream("F:\\Eclipse\\com.ecommerce.dairyproducts\\src\\test\\resources\\TestData\\TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fizz);
		String cname = wb.getSheet("Testing Data").getRow(2).getCell(2).getStringCellValue();
		driver.findElement(By.xpath("//input[@class='inputFieldWithPlaceholder newNameField inputNameField']")).sendKeys(cname);
		Thread.sleep(5000);
		String cdesp = wb.getSheet("Testing Data").getRow(2).getCell(3).getStringCellValue();
		driver.findElement(By.xpath("//textarea[@placeholder='Enter Customer Description']")).sendKeys(cdesp);
		Thread.sleep(5000);
		driver.quit();

	}

}
//import from generic utility
