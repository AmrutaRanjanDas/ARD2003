package ClassOne;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdvanceXpathSecondOperation {

	public static void main(String[] args) throws InterruptedException  {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[starts-with(@class,'Pke_EE')]")).sendKeys("i phone 16");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Price -- High to Low']")).click();
		Thread.sleep(2000);
		List<WebElement> productName = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
		List<WebElement> productPrice = driver.findElements(By.xpath("//div[@class='Nx9bqj _4b5DiR']"));
		for(int i=0;i<productName.size();i++) {
			String pName = productName.get(i).getText();
			String pPrice = productPrice.get(i).getText();
			System.out.println(pName+ " ----------> " +pPrice);
		}
		driver.close();
	}

}
