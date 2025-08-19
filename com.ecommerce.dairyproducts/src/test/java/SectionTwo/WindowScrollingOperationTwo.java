package SectionTwo;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowScrollingOperationTwo {

	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
//		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//section[text()='Scroll']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@href='/ui/scroll']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Horizontal']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Open In New Tab']")).click();
		Thread.sleep(2000);
		
		String ParentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			if(!id.equals(ParentId)) 
				driver.switchTo().window(id);
		}
		Thread.sleep(2000);
		
		
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(2000,0);");
		
		
//		Robot r = new Robot();
//		for(int i=0;i<6;i++) {
//			r.keyPress(KeyEvent.VK_RIGHT);
//			r.keyRelease(KeyEvent.VK_RIGHT);
//		}
//		Thread.sleep(2000);
		driver.quit();
		
		

	}

}
