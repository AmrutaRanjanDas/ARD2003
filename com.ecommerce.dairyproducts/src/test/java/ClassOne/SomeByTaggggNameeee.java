package ClassOne;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SomeByTaggggNameeee {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		List<WebElement> linkElement = driver.findElements(By.tagName("a"));
		for(WebElement link:linkElement) {
			System.out.println(link.getText());
			Thread.sleep(1000);
		}
	}
}
