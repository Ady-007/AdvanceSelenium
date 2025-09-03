package helperAttributes;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	@Test(priority =  0)
	
	public void amazon()
	{
		Reporter.log("Amazon executed",true);
	
	}
	
	@Test(priority = 2)
	public void bms()
	{
		Reporter.log("BookMyShow executed",true);
	}
	
	@Test(priority = 3)
	public void flipkart()
	{
		Reporter.log("Flipkart executed",true);
	}
	
}
