package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstXpathOperation {

	public static void main(String[] args) throws InterruptedException {
		String expectedUrl = "https://www.flipkart.com/search?q=iphone%2016&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=on&as=off";
 		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@placeholder,'Search for Products, Brands and More')]")).sendKeys("iphone 16");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(@aria-label,'Search for Products, Brands and More')]")).click();
		Thread.sleep(2000);
		String actualUrl = driver.getCurrentUrl();
		if(actualUrl.contains(expectedUrl)) {
			System.out.println("its a page");
		}else {
			System.out.println("its not a page");
		}
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[contains(text(),'Price -- High to Low')]")).click();
		Thread.sleep(4000);
//		driver.close();		

	}

}
