package SectionTwo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameOperationTwo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
//		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//section[text()='Frames']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='iframes']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Window Alert Frame']")).click();
		Thread.sleep(5000);
		WebElement iframeElement = driver.findElement(By.cssSelector(".w-full.h-96"));
        driver.switchTo().frame(iframeElement);
		WebElement btn = driver.findElement(By.xpath("//p[text()='A high-performance laptop with Retina display.']/following-sibling::span/following-sibling::button"));
		btn.click();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
//		WebElement iframeElement1 = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
//		driver.switchTo().frame(iframeElement1);
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//button[text()='Pay Now']")).click();
		driver.switchTo().alert().accept();
		driver.close();
		
	}

}
