package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdvanceXpathSeventhOperation {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Check Box']")).click();
		Thread.sleep(2000);
		WebElement echeckbox = driver.findElement(By.xpath("//input[@id='domain_a']"));
		Thread.sleep(2000);
		WebElement scheckbox = driver.findElement(By.xpath("//input[@id='mode_b']"));
		Thread.sleep(2000);
		WebElement rtspcheckbox = driver.findElement(By.xpath("//input[@id='mode_e']"));
		Thread.sleep(2000);
		echeckbox.click();
		Thread.sleep(2000);
		scheckbox.click();
		Thread.sleep(2000);
		rtspcheckbox.click();
		Thread.sleep(2000);
		if(echeckbox.isSelected() && echeckbox.isSelected() && echeckbox.isSelected()) {
			System.out.println("success");
		}
		else {
			System.out.println("unsuccess");
		}
		driver.quit();
		
	}

}