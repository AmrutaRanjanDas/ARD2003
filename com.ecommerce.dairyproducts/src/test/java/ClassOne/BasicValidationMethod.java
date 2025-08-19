 package ClassOne;

import org.openqa.selenium.chrome.ChromeDriver;

public class BasicValidationMethod {
	public static void main(String[] args) throws InterruptedException {
		String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		String expectedTitle = "OrangeHRM";
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
	    String actualUrl = driver.getCurrentUrl();
	    String actualTitle = driver.getTitle();
	    String sourceCode = driver.getPageSource();
	    
	    System.out.println(actualUrl);
	    System.out.println(actualTitle);
	    System.out.println(sourceCode);
	    
	    if(actualUrl.contains(expectedUrl)) {
	    		System.out.println("DEMO page of url is displayed");
	    }
	    else {
	    		System.out.println("demo page of url is not displayed");
	    }
	    if(actualTitle.contains(expectedTitle)) {
    			System.out.println("DEMO page of title is displayed");
	    }
	    else {
    			System.out.println("demo page of title is not displayed");
	    }
	    
	}
}
