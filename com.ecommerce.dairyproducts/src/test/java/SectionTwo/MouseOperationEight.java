package SectionTwo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOperationEight {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://petdiseasealerts.org/forecast-map/#/");
		driver.manage().window().maximize();
//		WebElement wasington = driver.findElement(By.xpath(""));
		Actions act = new Actions(driver);
		act.moveByOffset(480, 158).perform();
		Thread.sleep(2000);
		act.click().perform();
		
	}

}
