package com.actiTime.GenericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver;
	ReadDataFromPropertyFileForActiTime r = new ReadDataFromPropertyFileForActiTime();
	@BeforeSuite
	public void ConnectToDataBase() {
		Reporter.log("DataBase is Connected",true);
	}
	@BeforeTest
	@Parameters("browser")
	public String LaunchingBrowser(@Optional("chrome")   String BROWSER) throws IOException {
		
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		else {
			driver = new ChromeDriver(); 
		}
		
//		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		String URl = r.ReadDataFromPropertyFile("url");
		driver.get(URl);
		Reporter.log("Browser Launched and Navigate To Application",true);
		return URl;
		
	}
	@BeforeMethod
	public void LoginToActiTime() throws IOException {
		String user = r.ReadDataFromPropertyFile("username");
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(user);
		String pass = r.ReadDataFromPropertyFile("password");
		driver.findElement(By.xpath("//input[@name='pwd']")).sendKeys(pass);
		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		Reporter.log("Login  Done  Successsfully",true);
	}
	@AfterMethod
	public void LogoutFromActitime() {
		driver.findElement(By.xpath("//a[@id='logoutLink']")).click();
		Reporter.log("Logout Done Successfully",true);
	}
	@AfterTest
	public void CloseBrowser() {
		driver.quit();
		Reporter.log("browser closed",true);
	}
	@AfterSuite
	public void DisconnectDataBase() {
		Reporter.log("Data Base was Closed",true);
	}
}
