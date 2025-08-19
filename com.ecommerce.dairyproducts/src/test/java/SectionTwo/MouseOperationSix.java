package SectionTwo;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class MouseOperationSix {

	public static void main(String[] args) throws InterruptedException, IOException {

		 
			WebDriver driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.manage().window().maximize();
			driver.get("https://www.flipkart.com/");

			driver.findElement(By.xpath("//input[@name='q']")).sendKeys("i phone 16",Keys.ENTER);
			Thread.sleep(2000);
			WebElement Validation = driver.findElement(By.xpath("//span[@class='BUOuZu']"));
			Thread.sleep(2000);
			if(Validation.isDisplayed()) {
				System.out.println("SUCCESS");
			}else {
				System.out.println("NOT SUCCESS");
			}
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[text()='Price -- High to Low']")).click();
			Thread.sleep(8000);
		    WebElement leftPointer = driver.findElement(By.xpath("//div[@class='iToJ4v Kaqq1s']/div"));
		    WebElement rightPointer = driver.findElement(By.xpath("//div[@class='iToJ4v D0puJn']/div"));
		    
		    Actions act = new Actions(driver);
		    act.dragAndDropBy(leftPointer, 100, 0).perform();
		    Thread.sleep(3000);
		    act.dragAndDropBy(rightPointer, -100, 0).perform();
		    Thread.sleep(2000);
		    
		    
		    TakesScreenshot ts = (TakesScreenshot)driver;
		    File src = ts.getScreenshotAs(OutputType.FILE);
		    File dest = new File("F:\\Eclipse\\com.ecommerce.dairyproducts\\FFFooollldddeeerrr\\image2.png");
		    Files.copy(src, dest);
		    Thread.sleep(5000);
		    driver.close();
		  	
		
	}	

}
