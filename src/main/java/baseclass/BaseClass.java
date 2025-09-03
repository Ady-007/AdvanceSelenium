package baseclass;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import GenericUtility.PropertiesFileUtility;
import POM.HomePage;
import POM.loginPage;

public class BaseClass {
	
	public WebDriver driver = null;
	public static  WebDriver sdriver = null;	
	public PropertiesFileUtility putil = new PropertiesFileUtility();
	
	@BeforeSuite (groups = {"Smoke","Regression"})
	public void beforesuite() {
		Reporter.log("DB Connectivity open",true);		
	}
	
	@BeforeTest (groups = {"Smoke","Regression"})
	public void beforetest() {
		System.out.println("preconditions");
	}

	@Parameters("browser")   // ✅ accept browser from XML
	@BeforeClass (groups = {"Smoke","Regression"})
	public void beforeclass(@Optional("edge") String browser) throws IOException {
		// pick browser from testng.xml
		if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else {
			throw new IllegalArgumentException("Invalid browser: " + browser);
		}
		sdriver = driver;
		System.out.println("Launching browser: " + browser);
		driver.manage().window().maximize();
	}
		
	@BeforeMethod (groups = {"Smoke","Regression"})
	public void beforemethod() throws IOException {
		String BROWSER = putil.toGetDataFromPropertiesFile("Browser");
		String URL = putil.toGetDataFromPropertiesFile("Url");
		String USERNAME = putil.toGetDataFromPropertiesFile("Username");
		String PASSWORD = putil.toGetDataFromPropertiesFile("Password");
		driver.get(URL);
		loginPage lp = new loginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPW().sendKeys(PASSWORD);
		lp.getloginbtn().click();
		System.out.println("Login is Done");
		
	}
	
		@AfterMethod (groups = {"Smoke","Regression"})
		public void aftermethod() {
			HomePage hp = new HomePage(driver);
			hp.getUserIcon().click();
			hp.getLogoutBtn().click();
			System.out.println("Logout is Done");
	}
		
		@AfterClass (groups = {"Smoke","Regression"})
		public void afterclass() {
			driver.quit();
			
	}
		
		@AfterTest (groups = {"Smoke","Regression"})
		public void aftertest() {
			System.out.println("Post Condition");
	}
		
		
		@AfterSuite (groups = {"Smoke","Regression"})
		public void aftersuite() {
			Reporter.log("DB Connectivity close",true);
	}
		
	
}
