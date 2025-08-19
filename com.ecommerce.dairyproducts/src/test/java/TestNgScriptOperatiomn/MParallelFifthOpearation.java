package TestNgScriptOperatiomn;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class MParallelFifthOpearation {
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
//		System.setProperty("webdriver.edge.driver", "F:\\selenium\\edgeDriver\\msedgedriver.exe");
		driver = new EdgeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(5000);
		Reporter.log("EdgeBrowser Was Launched",true);
		driver.close();
	}

}
