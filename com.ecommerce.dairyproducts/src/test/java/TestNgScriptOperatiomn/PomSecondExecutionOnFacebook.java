package TestNgScriptOperatiomn;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import POMOrObjectRepository.FacebookLoginPage;

public class PomSecondExecutionOnFacebook {
	@Test
	public void getfacebook() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		FacebookLoginPage f = new FacebookLoginPage(driver);
		WebElement element = f.getUntbx();
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		element.sendKeys("abc@gmail.com");
		Thread.sleep(2000);
		driver.close();
		
	}
	

}
