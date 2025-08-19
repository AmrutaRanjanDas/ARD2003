package TestNgScriptOperatiomn;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class CreateCustomerTestNgSecondOperation {
	
	
	@Test(invocationCount = 3,priority = 3)
	public void getdelete() {
		Reporter.log("Customer Deleted",true);
	}
	
	@Test(priority = 1)
	public void getmodify() {
		Reporter.log("Customer Modified",true);
	}
	
	@Test(priority = 2)
	public void getcreate() {
		Reporter.log("Customer Created",true);
	}
	
	@Test(invocationCount = 5)
	public void getadd() {
		Reporter.log("Customer Added",true);
		Assert.fail();
	}

}
