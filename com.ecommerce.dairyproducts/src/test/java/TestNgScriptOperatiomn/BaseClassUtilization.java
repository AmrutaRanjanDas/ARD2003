package TestNgScriptOperatiomn;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.actiTime.GenericLibrary.BaseClass;

public class BaseClassUtilization extends BaseClass{
	
	@Test
	public void clickOnTask() throws InterruptedException {
		driver.findElement(By.xpath("//div[.='Tasks']")).click();
		Thread.sleep(5000);
		Reporter.log("Clicked On Task",true);
	}
	
	@Test
	public void  clickOnUsers() throws InterruptedException {
		driver.findElement(By.xpath("//div[text()='Users']")).click();
		Thread.sleep(5000);
		Reporter.log("Clicked on users",true);
	}
	

}
