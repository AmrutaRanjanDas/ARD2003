package TestNgScriptOperatiomn;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ValidationWithAssertOperation {
	@Test
	public void Validations() throws InterruptedException {
		String expectedTitle = "Facebook –log in or sign up";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
//		WebElement ele = driver.findElement(By.xpath("//div[text()='Log in to Facebook']"));
//		Thread.sleep(2000);
//		if(ele.isDisplayed()) {
//			System.out.println("Its verified");
//		}
//		else {
//			System.out.println("its not verified");x
//		}
//		Thread.sleep(2000);
		
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		
//		Assert.assertNotEquals(actualTitle, expectedTitle);
		
//		Assert.assertEquals(actualTitle, expectedTitle);
		
		SoftAssert s = new SoftAssert();
		s.assertEquals(actualTitle, expectedTitle);
		
//		if(expectedTitle.contains(actualTitle)) {
//			System.out.println("pass");
//		}
//		else {
//			System.out.println("fail");
//		}
		driver.quit();
		s.assertAll();
		
		
	}

}
