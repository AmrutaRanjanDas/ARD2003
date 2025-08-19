package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdvanceXpathFourthOperation {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {
		String expectedTooltip = "Enter your Name";
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[text()='With ToolTip']")).click();
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("//input[@title='Enter your Name']"));
		String actualTooltip = element.getAttribute("title");
		Thread.sleep(2000);
		System.out.println(actualTooltip);
		if(actualTooltip.contains(expectedTooltip)) {
			System.out.println("Success");
		}
		else {
			System.out.println("Not Success");
		}
		
		
	}

}
