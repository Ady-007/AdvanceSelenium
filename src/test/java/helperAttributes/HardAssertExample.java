package helperAttributes;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import javax.annotation.Nullable;
import org.openqa.selenium.WebDriver;
public class HardAssertExample {
@Test
	
	public void demo() {
		String expectedTitle = "facebook login to sign up";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		@Nullable
		String actualTitle = driver.getTitle();
		
		//Assert.assertEquals(expectedTitle, actualTitle);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(expectedTitle, actualTitle);
		System.out.println("Step1");
		System.out.println("Step2");
		soft.assertAll();
		
		
		
		
	}
}
