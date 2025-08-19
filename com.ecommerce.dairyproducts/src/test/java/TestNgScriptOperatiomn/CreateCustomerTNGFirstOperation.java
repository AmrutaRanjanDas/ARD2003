package TestNgScriptOperatiomn;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class CreateCustomerTNGFirstOperation {
	@Test
	public void getCustomer() {
		Reporter.log("CUSTOMER CREATED",true);
	}
	
	@Test
	public void deleteCustomer() {
		Reporter.log("CUSTOMER DELETED");
	}
	
	@Test
	public void modifiedCustomer() {
		Reporter.log("CUSTOMER MODIFIED",false);
	}
	
	@Test
	public void updatedCustomer() {
		System.out.println("UPDATED CUSTOMER");
	}
	
	

}
