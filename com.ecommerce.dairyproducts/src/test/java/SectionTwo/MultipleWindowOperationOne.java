package SectionTwo;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowOperationOne {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("i phone 16");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='_2iLD__']")).click();
		Thread.sleep(2000);
		List<WebElement> allProducts = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
		allProducts.get(0).click();
		Thread.sleep(2000);
		String ParentId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			if(!id.equals(ParentId)) 
				driver.switchTo().window(id);
		}
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[contains(@class,'QqFHMw vslbG+ In9uk2')]")).click();
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.xpath("//a[@class='T2CNXf QqLTQ-']"));
		if(ele.isDisplayed()) {
			System.out.println("success");
		}else {
			System.out.println("not success");
		}
		Thread.sleep(2000);
		String amount = driver.findElement(By.xpath("//div[@class='PWd9A7 xvz6eC']/div[@class='_1Y9Lgu']/span")).getText();
		System.out.println(amount);
		driver.quit();
		

	}

}
