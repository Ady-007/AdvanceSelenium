package helperAttributes;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethod {
	@Test
	
	public void createacc() {
		Reporter.log("created",true);
		
			}
	
	@Test(dependsOnMethods = "createacc") 
	public void editacc() {
		Reporter.log("edited",true);
	}
	
	
	@Test (dependsOnMethods = "editacc")
	public void deletedacc() {
		Reporter.log("deleted",true);
	}

}
