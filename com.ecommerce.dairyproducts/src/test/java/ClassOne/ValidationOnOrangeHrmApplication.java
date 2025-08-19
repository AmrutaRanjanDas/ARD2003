package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationOnOrangeHrmApplication {

	public static void main(String[] args) throws InterruptedException {
		String expectedUrl="dashboard";
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(1000);
		WebElement userName = driver.findElement(By.name("username"));
		userName.sendKeys("Admin");
		WebElement userPassword = driver.findElement(By.name("password"));
		userPassword.sendKeys("admin123");
		WebElement userSubmit = driver.findElement(By.tagName("button"));
		userSubmit.click();
		
		String actualUrl = driver.getCurrentUrl();
		
		System.out.println(expectedUrl);
		System.out.println(actualUrl);
		
		if(actualUrl.contains(expectedUrl)) {
			System.out.println("its login page");
		}
		else {
			System.out.println("its not login page");
		}
	}

}
