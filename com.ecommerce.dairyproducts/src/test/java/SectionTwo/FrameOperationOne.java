package SectionTwo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameOperationOne {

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
		
		driver.switchTo().frame(0);
		
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("Amruta", Keys.TAB, "Amruta@123", Keys.ENTER);
		Thread.sleep(2000);
		
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//a[text()='Nested iframe']")).click();
		Thread.sleep(2000);
		
//		WebElement FrameElement = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
//		driver.switchTo().frame(FrameElement);
//		Thread.sleep(2000);
		
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		Thread.sleep(2000);
			
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Admin@gmail.com", Keys.TAB, "Admin@1234", Keys.TAB, "Admin@1234", Keys.ENTER);
		Thread.sleep(2000);
		
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//a[text()='Nested with Multiple iframe']")).click();
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Admin@gmail.com");
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		
		driver.switchTo().frame(1);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Admin@1234");
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		
		driver.switchTo().frame(2);
		driver.findElement(By.xpath("//input[@id='confirm']")).sendKeys("Admin@1234");
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		
		driver.switchTo().frame(3);
		driver.findElement(By.xpath("//button[@id='submitButton']")).click();
		driver.quit();
	}

}
