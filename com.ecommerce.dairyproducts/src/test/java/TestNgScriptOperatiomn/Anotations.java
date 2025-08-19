package TestNgScriptOperatiomn;


import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Anotations {
	@BeforeSuite
	public void DataBaseConnections(){
		Reporter.log("DataBase Conneted",true);
	}
	@BeforeTest
	public void LaunchingBrowser() {
		Reporter.log("Browser Launched",true);
	}
	@BeforeMethod
	public void Login() {
		Reporter.log("Login Succesful",true);
	}
	@Test
	public void CreateCustomer() {
		Reporter.log("Customer Created",true);
	}
	@AfterMethod
	public void Logout() {
		Reporter.log("Logout Succesful",true);
	}
	@AfterTest
	public void ClosingBrowser() {
		Reporter.log("Browser Closed",true);
	}
	@AfterSuite
	public void CloseDatabaseConnection() {
		Reporter.log("DataBase Disconnected",true);
	}
}
