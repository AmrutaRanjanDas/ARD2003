package ClassOne;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentOne {

	public static void main(String[] args) throws InterruptedException {
		String expectedUrl = "https://www.flipkart.com/";
		String expectedTitle = "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
		
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(4000);
		driver.manage().window().maximize();
		Thread.sleep(4000);
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		Thread.sleep(4000);
		driver.navigate().back();
		Thread.sleep(4000);
		driver.manage().window().setSize(new Dimension(400, 900));
		Thread.sleep(4000);
		driver.manage().window().setPosition(new Point(500, 800));
		Thread.sleep(4000);
		driver.manage().window().minimize();
		Thread.sleep(4000);
		driver.manage().window().maximize();
		Thread.sleep(4000);
		driver.navigate().forward();
		Thread.sleep(4000);
		driver.navigate().back();
		Thread.sleep(4000);
		driver.navigate().forward();
		Thread.sleep(4000);
		driver.navigate().refresh();
		Thread.sleep(4000);
		
		String actualUrl = driver.getCurrentUrl();
		String actualTitle = driver.getTitle();
		String SourceCode = driver.getPageSource();
		System.out.println(actualUrl);
		System.out.println(actualTitle);
		System.out.println(SourceCode);
		
		if(actualUrl.contains(expectedUrl)) {
			System.out.println("It's A FlipKart URL");
		}
		else {
			System.out.println("It's not A FlipKart URL");
		}
		if(actualTitle.contains(expectedTitle)) {
			System.out.println("It's A FlipKart Title");
		}
		else {
			System.out.println("It's not A FlipKart Title");
		}
	}

}
