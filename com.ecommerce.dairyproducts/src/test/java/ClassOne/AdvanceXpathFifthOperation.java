package ClassOne;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdvanceXpathFifthOperation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("i phone 16");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
//		WebElement validateProductListPage = driver.findElement(By.xpath("//span[@class='BUOuZu']"));
//		if(validateProductListPage.isDisplayed()) {
//			System.out.println("its displayed");
//		}else {
//			System.out.println("its not displayed");
//		}
		
		driver.findElement(By.xpath("//div[text()='Price -- Low to High']")).click();
		Thread.sleep(2000);
			
		List<WebElement> addToCompare = driver.findElements(By.xpath("//span[text()='Add to Compare']"));
//			int count =1;
		for(int i=0;i<addToCompare.size();i++)
		{
			if(i==0 || i==2 || i==4 || i==(addToCompare.size()-1))
			{
				addToCompare.get(i).click();
			}		
		}
//			for(WebElement ele:addToCompare) {
//				if(count==1 || count==3 || count==5 || count==addToCompare.size()-1) {
//					ele.click();
//				}
//				count ++;
//			}
		Thread.sleep(20000);
		addToCompare.get(addToCompare.size()-2).click();
		List<WebElement> alertMsg = driver.findElements(By.xpath("//div[text()='You have already selected 4 products']"));
		if(!alertMsg.isEmpty())
		{
			System.out.println("You have already selected 4 products");
		}
		else
		{
			System.out.println("Error message not displayed");
		}
//		for(int i=0;i<addToCompare.size();i++)
//		{
//			addToCompare.get(i).click();
//			List<WebElement> alertMsg = driver.findElements(By.xpath("//div[text()='You have already selected 4 products']"));
//			if(!alertMsg.isEmpty())
//			{
//				System.out.println("You have already selected 4 products");
//				break;
//			}
//		}
		
		WebElement validateProductListPage = driver.findElement(By.xpath("//span[@class='BUOuZu']"));
		if(validateProductListPage.isDisplayed()) {
			System.out.println("its displayed");
		}else {
			System.out.println("its not displayed");
		}
		
		driver.quit();
		
	}

}
