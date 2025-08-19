package SectionTwo;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class WindowScrollCalendarScreenshot {

	public static void main(String[] args) throws InterruptedException, IOException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
//		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//section[text()='Scroll']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[@class='poppins text-[14px]']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Within The Frame']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Horizontal']")).click();
		Thread.sleep(2000);
		
		driver.switchTo().frame(0);
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(3000,0)");
		
		String ParentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			if(!id.equals(ParentId))
				driver.switchTo().window(id);
		}
		Thread.sleep(5000);
		
//		Robot r = new Robot();
//		for(int i=0; i<=25;i++) {
//			r.keyPress(KeyEvent.VK_RIGHT);
//			r.keyRelease(KeyEvent.VK_RIGHT);
//		}
		
//		JavascriptExecutor jse = (JavascriptExecutor)driver;
//		jse.executeScript("window.scrollBy(3000,0)");
		
		Calendar cal = Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-YY hh-mm-ss");
		String dateTimeStamp = sdf.format(d);
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("F:\\Eclipse\\com.ecommerce.dairyproducts\\FFFooollldddeeerrr\\image4-"+ dateTimeStamp +".png");
		Files.copy(src, dest);
		driver.quit();

	}

}
