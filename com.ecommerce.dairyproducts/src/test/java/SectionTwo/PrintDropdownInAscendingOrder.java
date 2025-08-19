package SectionTwo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PrintDropdownInAscendingOrder {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[.='Dropdown']")).click();
		Thread.sleep(2000);
		
		WebElement CountryDropdownEle = driver.findElement(By.xpath("//select[@id='select3']"));
		Select CountryDropdown = new Select(CountryDropdownEle);
		CountryDropdown.selectByVisibleText("India");
		Thread.sleep(2000);
		
		WebElement StateDropdownEle = driver.findElement(By.xpath("//select[@id='select5']"));
		Select StateDropdown = new Select(StateDropdownEle);
		Thread.sleep(2000);
		List<WebElement> allStateElements =StateDropdown.getOptions();
		List<String> allStateOptions = new ArrayList<String>();
		for(WebElement state:allStateElements) {
			allStateOptions.add(state.getText());
		}
		Collections.sort(allStateOptions);
		System.out.println(allStateOptions);
		
		Thread.sleep(2000);
		driver.close();

	}

}
