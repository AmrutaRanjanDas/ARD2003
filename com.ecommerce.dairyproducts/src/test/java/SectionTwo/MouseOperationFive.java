package SectionTwo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOperationFive {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Double Click']")).click();
		Thread.sleep(2000);
		WebElement doubleClick = driver.findElement(By.xpath("//button[text()='No']"));
		Actions act = new Actions(driver);
		act.doubleClick(doubleClick).perform();
		Thread.sleep(2000);
		
		WebElement Validation = driver.findElement(By.xpath("//span[text()='You selected \"No\"']"));
		if(Validation.isDisplayed()) {
			System.out.println("success");
		}else {
			System.out.println("not success");
		}
		driver.quit();

	}

}
