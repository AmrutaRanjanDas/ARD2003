package SectionTwo;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopupMessageThree {

	public static void main(String[] args) throws InterruptedException {
		String expectedTitleLuxuryWatch="Luxury Watch";
		String expectedTitleMobile="High-End Mobile Phone";
		String expectedTitleLaptop="High-Performance Laptop";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Multiple Windows']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		
		String parentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			driver.switchTo().window(id);
			String actualTitle=driver.getTitle();
			Thread.sleep(2000);
			if(actualTitle.contains(expectedTitleLaptop)) 
				driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
			else if(actualTitle.contains(expectedTitleMobile))
				driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
			else if(actualTitle.contains(expectedTitleLuxuryWatch))
				driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		}
		Thread.sleep(2000);
		driver.quit();
		
	}

}
