package SectionTwo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOperationFour {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Right Click']")).click();
		Thread.sleep(2000);
		
		
		WebElement ele = driver.findElement(By.xpath("//button[text()='Right Click']"));
		Actions act = new Actions(driver);
		act.contextClick(ele).perform();
		
		driver.findElement(By.xpath("//div[text()='Yes']")).click();
		WebElement Validation = driver.findElement(By.xpath("//span[text()='You selected \"Yes\"']"));
		if(Validation.isDisplayed()) {
			System.out.println("verified");
		}else {
			System.out.println("not verified");
		}
		driver.close();
	}

}
