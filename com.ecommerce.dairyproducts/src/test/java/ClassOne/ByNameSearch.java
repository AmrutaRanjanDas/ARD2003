package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByNameSearch {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement nameTextField = driver.findElement(By.name("name"));
		nameTextField.sendKeys("Amruta");
		Thread.sleep(2000);
		WebElement emailTextField = driver.findElement(By.name("email"));
		emailTextField.sendKeys("amrutaranjandas0@gmail.com");
		Thread.sleep(2000);
		WebElement passwordTextField = driver.findElement(By.name("password"));
		passwordTextField.sendKeys("Amruta@123");
		Thread.sleep(2000);

	}

}
