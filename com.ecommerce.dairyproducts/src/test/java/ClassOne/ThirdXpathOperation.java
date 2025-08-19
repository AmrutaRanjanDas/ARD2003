package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ThirdXpathOperation {

	public static void main(String[] args) throws InterruptedException {
		String expectedUrl = "https://demoapps.qspiders.com/ui/button?sublist=0";
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(2000);
	
		String actualUrl = driver.getCurrentUrl();
		if(actualUrl.contains(expectedUrl)) {
			System.out.println("its button page");
		}else {
			System.out.println("its not button page");
		}
		driver.findElement(By.xpath("//button[@id='btn']")).click();
		Thread.sleep(2000);
		WebElement message = driver.findElement(By.xpath("//span[@class='text-green-600 p-1 px-2 ms-2 rounded-md']"));
		if(message.isDisplayed()) {
			System.out.println("its a message");
		}else {
			System.out.println("its not a message");
		}
	}

}































