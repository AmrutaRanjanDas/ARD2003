package SectionTwo;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class SecondCalendarOperation {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//section[text()='Date & Time Picker']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Time Picker']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Time Picker Clock']")).click();
		driver.findElement(By.xpath("//input[@id=':r3:']")).click();
		WebElement hourAndMinute = driver.findElement(By.xpath("//div[@class='MuiClockPointer-thumb css-118whkv']"));
//		WebElement minute = driver.findElement(By.xpath(""));
		
		Actions act = new Actions(driver);
		act.dragAndDropBy(hourAndMinute, 75, 140).perform();
		Thread.sleep(2000);
		act.dragAndDropBy(hourAndMinute, 43, 168).perform();
		driver.findElement(By.xpath("//span[text()='PM']")).click();
		driver.findElement(By.xpath("//button[text()='OK']")).click();
		Thread.sleep(3000);
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("F:\\Eclipse\\com.ecommerce.dairyproducts\\FFFooollldddeeerrr\\image3.png");
		Files.copy(src, dest);
		Thread.sleep(2000);
		driver.close();
	}

}
