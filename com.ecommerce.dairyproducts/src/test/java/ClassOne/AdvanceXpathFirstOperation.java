package ClassOne;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class AdvanceXpathFirstOperation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[starts-with(@class,'Pke_EE')]")).sendKeys("i phone 16");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
		
//		List<WebElement> element = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
//		for(int i=0;i<element.size();i++)
//		{
//			String priceXpath = "(//div[@class='Nx9bqj _4b5DiR'])["+(i+1)+"]";
//			WebElement price = driver.findElement(By.xpath(priceXpath));
//			System.out.println(element.get(i).getText()+"------>"+price.getText());
//		}
//		driver.close();
		
		WebElement productName = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 128 GB)']"));
		WebElement productPrice = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 128 GB)']/../following-sibling::div[@class='col col-5-12 BfVC2z']/div[@class='cN1yYO']/div[@class='hl05eU']/div[@class='Nx9bqj _4b5DiR']"));
		String pName = productName.getText();
		String pPrice = productPrice.getText();
		System.out.println(pName + " -----------> " + pPrice);
		
		driver.close();
		
		
		 
	}

}
