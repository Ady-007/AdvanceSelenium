package ImplementationofListeners;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.ExcelFileUtility;
import GenericUtility.PropertiesFileUtility;
import Listeners.ListenerImplementation;
import POM.CampaignPage;
import POM.HomePage;
import POM.loginPage;
import baseclass.BaseClass; 

@Listeners(ListenerImplementation.class)

public class CreateCampaignWithMandatoryFieldsTest extends BaseClass 
  

{    @Test (groups = "Regression")
	public void CreateCampaignWithMandatoryFields() throws IOException {
		
        //public static void main(String[] args) throws IOException 
	
    	PropertiesFileUtility putil = new PropertiesFileUtility();
    	ExcelFileUtility eutil = new ExcelFileUtility();
    	
    	
    	//Read data from Excel 
    	String campname = eutil.toGetDataFromExcelFile("Campaign", 1, 2);
    	String size = eutil.toGetDataFromExcelFile("Campaign", 1, 3);

        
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
    }
}
