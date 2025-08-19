package TestNgScriptOperatiomn;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class MGroupFirstOperation {
	
	@Test(groups = "smoke")
	public void getdelete() {
		Reporter.log("Customer Deleted",true);
	}
	
	@Test(groups = "regresion")
	public void getmodify() {
		Reporter.log("Customer Modified",true);
	}
	
	@Test(groups = {"smoke","regresion"})
	public void getcreate() {
		Reporter.log("Customer Created",true);
	}
	
	@Test(groups = "functionality")
	public void getadd() {
		Reporter.log("Customer Added",true);
		Assert.fail();
	}

}
