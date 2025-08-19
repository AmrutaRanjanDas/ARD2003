package SectionTwo;


import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;



public class DropdownAndScreenShortFirstOperation {

	public static void main(String[] args) throws InterruptedException, IOException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		driver.manage().window().maximize();
		Thread.sleep(20000);
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin",Keys.TAB,"admin123",Keys.ENTER);
		Thread.sleep(20000);
		driver.findElement(By.xpath("//span[text()='PIM']")).click();
		Thread.sleep(20000);
		driver.findElement(By.xpath("//label[text()='Employment Status']/../following-sibling::div/div/div")).click();
		Thread.sleep(20000);
//		driver.findElement(By.xpath("//span[text()='Freelance']")).click();
//		Thread.sleep(2000);
		Robot t = new Robot();
		for(int i=0;i<3;i++) {
			t.keyPress(KeyEvent.VK_DOWN);
			t.keyRelease(KeyEvent.VK_DOWN);
			Thread.sleep(20000);
		}
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("F:\\kasakasa\\orangeHRM.jpg");
		Files.copy(src, dest);
		driver.quit();
		
		

	}

}
