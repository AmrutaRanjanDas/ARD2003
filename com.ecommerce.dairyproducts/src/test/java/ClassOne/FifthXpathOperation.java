package ClassOne;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FifthXpathOperation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("i phone 16");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		WebElement message = driver.findElement(By.xpath("//span[@class='BUOuZu']"));
		if(message.isDisplayed()) {
			System.out.println("yes its the page");
		}else {
			System.out.println("No its not the page");
		}
		driver.findElement(By.xpath("//div[text()='Price -- High to Low']")).click();
		Thread.sleep(2000);
		List<WebElement> linkElement = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
		
		for(WebElement link:linkElement) {
			System.out.println(link.getText());
		}
	}

}
