package SectionTwo;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WindowScrollingOperationOne {

	public static void main(String[] args) throws AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		
		//USING MOUSE ACTION
		WebElement ele = driver.findElement(By.xpath("//input[@class='desktop-searchBar']"));
		ele.sendKeys("handbags", Keys.ENTER);
		WebElement hoh = driver.findElement(By.xpath("//li[text()='Page 1 of 1207']"));
		Actions act = new Actions(driver);
		act.scrollToElement(hoh).perform();
		
		
		//USING KEYBOARD ACTION
//		Robot r = new Robot();
//		r.keyPress(KeyEvent.VK_PAGE_DOWN);
//		r.keyRelease(KeyEvent.VK_PAGE_DOWN);
		
		//USING JAVASCRIPT INTERFACE
//		JavascriptExecutor jse = (JavascriptExecutor)driver;
//		jse.executeScript("window.scrollBy(0,7000)");
	
	}

}
