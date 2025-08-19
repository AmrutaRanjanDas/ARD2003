package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FourthXpathOperation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//section[text()='Radio Button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='attended']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='willing_a']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id='btn']")).click();

	}

}
