package SectionTwo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOperationTwo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
		driver.findElement(By.xpath("//div[text()='Drag Me']")).click();		
		driver.findElement(By.xpath("//a[text()='Drag Position']")).click();
		
		
		WebElement MobileAccesseries = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
		WebElement LaptopAccessseries = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
		
		WebElement MobileCharger = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement MobileCover = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		
		WebElement LaptopCharger = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		WebElement LaptopCover = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		
		Actions act = new Actions(driver);
		
		act.dragAndDrop(LaptopCover, LaptopAccessseries).perform();
		act.dragAndDrop(LaptopCharger, LaptopAccessseries).perform();
		
		act.dragAndDrop(MobileCover, MobileAccesseries).perform();
		act.dragAndDrop(MobileCharger, MobileAccesseries).perform();
		
	}

}
