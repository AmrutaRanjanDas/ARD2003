package TestNgScriptOperatiomn;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class POMExecution {
	@Test
	public void getFacebook() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		WebElement fb = driver.findElement(By.xpath("//input[@id='email']"));
		driver.navigate().refresh();
		fb.sendKeys("abc@gmail.com");
		Thread.sleep(2000);
		driver.close();
	}

}
