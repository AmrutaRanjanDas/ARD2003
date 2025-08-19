package SectionThree;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.actiTime.GenericLibrary.FileUtility;



public class Utilization {

	public static void main(String[] args) throws IOException, InterruptedException {
		FileUtility f = new FileUtility();
		String URl = f.readDataFromPropertyFile("url");
		System.out.println(URl);
		String USERNAME = f.readDataFromPropertyFile("username");
		System.out.println(USERNAME);
		String pass = f.readDataFromPropertyFile("password");
		System.out.println(pass);
		String brow = f.readDataFromPropertyFile("browser");
		System.out.println(brow);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URl);
		driver.manage().window().maximize(); 
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(USERNAME);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(pass, Keys.ENTER);
		Thread.sleep(5000);
		driver.quit();
		
	}

}
//FROM PACKAGE GENERIC UTILITIES AND CLASS FILEUTILIY