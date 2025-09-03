package helperAttributes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvocationCount {
	@Test(invocationCount = 3)
	
	public void login() throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://mvnrepository.com/");
	Thread.sleep(3000);
	driver.quit();
	
	
	}

}
