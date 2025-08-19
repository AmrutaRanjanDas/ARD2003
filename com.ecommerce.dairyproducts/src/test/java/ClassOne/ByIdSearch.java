package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class ByIdSearch {

	public static void main(String[] args) throws InterruptedException {
		RemoteWebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(4000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		WebElement name = driver.findElement(By.id("name"));
		name.sendKeys("Amruta");
		Thread.sleep(4000);
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("amrutaranjandas64@gmail.com");
		Thread.sleep(4000);
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("Amruta");
		Thread.sleep(4000);
		
		
	}

}
