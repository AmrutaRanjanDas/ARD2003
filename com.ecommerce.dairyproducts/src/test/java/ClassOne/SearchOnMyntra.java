package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchOnMyntra {

	public static void main(String[] args) throws InterruptedException {
		String expectedUrl = "https://www.myntra.com/casual-shirt";
		String expectedTitle = "Casual Shirt - Buy Casual Shirt online in India";
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement searchBar = driver.findElement(By.className("desktop-searchBar"));
		searchBar.sendKeys("casual shirt");
		Thread.sleep(2000);
		WebElement searchButtonn = driver.findElement(By.className("desktop-submit"));
		searchButtonn.click();
		Thread.sleep(2000);
		
		
		String actualUrl = driver.getCurrentUrl();
		String actualTitle = driver.getTitle();
		
		System.out.println(expectedUrl);
		System.out.println(actualUrl);
		System.out.println(expectedTitle);
		System.out.println(actualTitle);
		
		if(actualUrl.contains(expectedUrl)) {
			System.out.println("it's Myntra");
		}
		else {
			System.out.println("It's not myntra");
		}
		if(actualTitle.contains(expectedTitle)) {
			System.out.println("it's Myntra");
		}
		else {
			System.out.println("It's not myntra");
		}
		driver.close();
	}
	

}
