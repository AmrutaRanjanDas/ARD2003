package TestNgScriptOperatiomn;

import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actiTime.GenericLibrary.BaseClass;

@Listeners(ListenerImplementation2.class)

public class ListenerSecondOperation extends BaseClass {
	@Test
	public void toDoSomeTask() throws InterruptedException {
		driver.findElement(By.xpath("//div[.='Tasks']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='addNewButton']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[.='New Project']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//textarea[@placeholder='Add Project Description']")).sendKeys("hjgdfghh;lhgvhjbhlkjhgvbfghljhgfhgfcdv");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='closeProjectLightBoxBtn']")).click();
		
	}
	
	@Test
	public void getUserFromActiTime() throws InterruptedException {
		driver.findElement(By.xpath("//div[.='Users']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[.='New User']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='createUserPanel_firstNameField']")).sendKeys("bkjgfdgfkjg");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='createUserPanel_emailField']")).sendKeys("abc@gmail.com");
		Thread.sleep(2000);

//		Assert.fail();
	}

	
		
	
}
