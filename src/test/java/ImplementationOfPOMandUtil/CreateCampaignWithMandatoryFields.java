package ImplementationOfPOMandUtil;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import GenericUtility.ExcelFileUtility;
import GenericUtility.PropertiesFileUtility;
import POM.CampaignPage;
import POM.HomePage;
import POM.loginPage;

public class CreateCampaignWithMandatoryFields
{
    public static void main(String[] args) throws IOException {
    	PropertiesFileUtility putil = new PropertiesFileUtility();
    	ExcelFileUtility eutil = new ExcelFileUtility();
	
    	String BROWSER = putil.toGetDataFromPropertiesFile("Browser");
    	String URL = putil.toGetDataFromPropertiesFile("Url");
    	String USERNAME = putil.toGetDataFromPropertiesFile("Username");
    	String PASSWORD = putil.toGetDataFromPropertiesFile("Password");
    	
    	//Read data from Excel 
    	String campname = eutil.toGetDataFromExcelFile("Campaign", 1, 2);
    	String size = eutil.toGetDataFromExcelFile("Campaign", 1, 3);
    	
    	// Launch browser
    	WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Login to NINZA CRM
        loginPage lp = new loginPage(driver);
        driver.get(URL);
        lp.getUN().sendKeys(USERNAME);
        lp.getPW().sendKeys(PASSWORD);
        lp.getloginbtn().click();
        
        // Create campaign
        HomePage hp = new HomePage(driver);
        hp.getCreatecampaign().click();
        
        CampaignPage cp = new CampaignPage(driver);
        cp.getCampaignNameTF().sendKeys(campname);
        cp.getTargetTF().sendKeys(size);
        cp.getCreateCampSubmitBtn().click();

        // Validation of toast message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toastmsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']"))
        );

        String msg = toastmsg.getText();
        if (msg.contains("TYP12")) {
            System.out.println("Campaign created successfully");
        } else {
            System.out.println("Campaign not created");
        }

        // Close toast message
        driver.findElement(By.xpath("//button[@aria-label='close']")).click();

        // Logout
           hp.getUserIcon().click();
           hp.getLogoutBtn().click();

        // Close browser
        driver.quit();
    }
}
