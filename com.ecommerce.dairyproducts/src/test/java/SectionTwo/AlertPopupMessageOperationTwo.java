package SectionTwo;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class AlertPopupMessageOperationTwo {

	public static void main(String[] args) throws InterruptedException, IOException {
		String expectedAlertMessage = "Enter a comment.";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Javascript']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Prompt']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//td[text()='SAMSUNG Galaxy']/../td[@class='px-4']/input")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Delete']")).click();
		Thread.sleep(2000);
		Alert alt = driver.switchTo().alert();
		alt.sendKeys("HELLO");
		Thread.sleep(2000);
		String actualAlertMessage = alt.getText();
		Thread.sleep(2000);
		alt.accept();
		if(actualAlertMessage.contains(expectedAlertMessage)) {
			System.out.println("Validated");
		}
		else {
			System.out.println("Not Validated");
		}
		Calendar cal = Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-YYYY hh-mm-ss");
		String dateTimeStamp = sdf.format(d);
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("F:\\Eclipse\\com.ecommerce.dairyproducts\\FFFooollldddeeerrr\\image4"+ dateTimeStamp +".png");
		Files.copy(src, dest);
		
		driver.close();
	}

}
