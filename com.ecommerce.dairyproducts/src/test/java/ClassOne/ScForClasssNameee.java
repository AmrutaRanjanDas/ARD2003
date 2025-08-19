package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScForClasssNameee {

	public static void main(String[] args) throws InterruptedException {
		
		String expectedUrl = "iphone";
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement searchBar = driver.findElement(By.className("Pke_EE"));
		searchBar.sendKeys("iphone 16");
		Thread.sleep(2000);
		WebElement searchSubmit = driver.findElement(By.className("_2iLD__"));
		searchSubmit.click();
		Thread.sleep(2000);
		String actualUrl = driver.getCurrentUrl();
		Thread.sleep(2000);
		System.out.println(expectedUrl);
		System.out.println(actualUrl);
		if(actualUrl.contains(expectedUrl)) {
			System.out.println("Product page is successfully showing");
		}
		else {
			System.out.println("Product page is not successfully showing");
		}
		driver.close();		

	}

}
