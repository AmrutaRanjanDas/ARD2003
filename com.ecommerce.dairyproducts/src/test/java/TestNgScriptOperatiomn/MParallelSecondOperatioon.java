package TestNgScriptOperatiomn;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class MParallelSecondOperatioon {
	WebDriver driver;
	@Test
	public void getChromeBrowser() throws InterruptedException {
		 driver = new ChromeDriver();
		 driver.get("https://www.facebook.com/");
		 Thread.sleep(5000);
		 Reporter.log("ChromeBrowser Was Launched",true);
		 driver.close();
	}
	
	@Test
	public void getFireFoxBrowser() throws InterruptedException {
		driver = new FirefoxDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(5000);
		Reporter.log("FireFox Was Launched",true);
		driver.close();
	}
	
	@Test
	public void getEdgeBrowser() throws InterruptedException {
		driver = new EdgeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(5000);
		Reporter.log("EdgeBrowser Was Launched",true);
		driver.close();
	}

}
