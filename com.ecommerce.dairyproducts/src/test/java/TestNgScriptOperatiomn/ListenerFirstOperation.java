package TestNgScriptOperatiomn;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actiTime.GenericLibrary.BaseClass;
@Listeners(ListenerImplementation.class)

public class ListenerFirstOperation extends BaseClass {
	@Test
	public void getCustomer() throws InterruptedException {
		driver.findElement(By.xpath("//div[.='Tasks']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='addNewButton']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[.='New Customer']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class='inputFieldWithPlaceholder newNameField inputNameField']")).sendKeys("Ard2003");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='greyButton cancelBtn']")).click();
		Thread.sleep(2000);
		Alert a = driver.switchTo().alert();
		a.accept();
		Thread.sleep(2000);
		Assert.fail();
		driver.quit();
		
		
	}
	@Test
	public void reportCustomer() throws InterruptedException {
		driver.findElement(By.xpath("//div[.='Reports']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[.='Create Widget']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Enter Widget Name']")).sendKeys("Arddassaddads");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[.='Add Widget']")).click();
		Thread.sleep(2000);
		Assert.fail();
		driver.quit();
		
	}

}
