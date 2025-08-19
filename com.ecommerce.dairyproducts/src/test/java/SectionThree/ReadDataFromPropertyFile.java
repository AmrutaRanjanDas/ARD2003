package SectionThree;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadDataFromPropertyFile {

	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream fizz = new FileInputStream(".\\src\\test\\resources\\TestData\\CD.property");
		Properties p = new Properties();
		p.load(fizz);
		String brw = p.getProperty("browser");
		String url = p.getProperty("url");
		String user = p.getProperty("username");
		String pass = p.getProperty("password");
		
		System.out.println(brw);
		System.out.println(url);
		System.out.println(user);
		System.out.println(pass);
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(user);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(pass);
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		Thread.sleep(20000);
		
		driver.quit();

	}

}
