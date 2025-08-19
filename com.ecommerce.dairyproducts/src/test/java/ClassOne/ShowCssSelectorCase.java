package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShowCssSelectorCase {

	public static void main(String[] args) throws InterruptedException {
			String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers";
			WebDriver driver = new ChromeDriver();
			
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			Thread.sleep(2000);
			WebElement personName = driver.findElement(By.cssSelector("input[placeholder='Username']"));
			personName.sendKeys("Admin");
			Thread.sleep(2000);
			
			WebElement personPassword = driver.findElement(By.cssSelector("input[type='password']"));
			personPassword.sendKeys("admin123");
			Thread.sleep(2000);
			
			WebElement personSubmit = driver.findElement(By.cssSelector("button[type='submit']"));
			personSubmit.click();
			Thread.sleep(2000);
			
			WebElement personAdmin = driver.findElement(By.cssSelector("a[href='/web/index.php/admin/viewAdminModule']"));
			personAdmin.click();
			Thread.sleep(2000);
			
			String actualUrl = driver.getCurrentUrl();
			if(actualUrl.contains(expectedUrl)) {
				System.out.println("its a admin page");
			}
			else {
				System.out.println("its not admin page");
			}
	}
}
