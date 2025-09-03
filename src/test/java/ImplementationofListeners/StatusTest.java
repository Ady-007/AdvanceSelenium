package ImplementationofListeners;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import GenericUtility.ExcelFileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.PropertiesFileUtility;
import GenericUtility.WebDriverUtility;
import POM.CampaignPage;
import POM.HomePage;
import POM.loginPage;
import baseclass.BaseClass;

public class StatusTest extends BaseClass {
	@Test (groups = "Smoke")
	
    public void Status() throws IOException {
        // Utilities
        PropertiesFileUtility putil = new PropertiesFileUtility();
        ExcelFileUtility eutil = new ExcelFileUtility();
        JavaUtility jutil = new JavaUtility();
        WebDriverUtility wutil = new WebDriverUtility();

        String campname = eutil.toGetDataFromExcelFile("Campaign", 1, 2);
        String size = eutil.toGetDataFromExcelFile("Campaign", 1, 3);
        String status = eutil.toGetDataFromExcelFile("Campaign", 1, 4);

        // Create Campaign
        HomePage hp = new HomePage(driver);
        hp.getCreatecampaign().click();

        CampaignPage cp = new CampaignPage(driver);
        cp.getCampaignNameTF().sendKeys(campname + jutil.toGetRandomNumber());
        cp.getTargetTF().sendKeys(size);
        cp.getStatusTF().sendKeys(status);
        cp.getCreateCampSubmitBtn().click();

        // Validation
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toastmsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']")));
        String msg = toastmsg.getText();
        if (msg.contains("TYP12")) {
            System.out.println("Campaign created successfully");
        } else {
            System.out.println("Campaign not created");
        }
        
        //Close toast message
        driver.findElement(By.xpath("//button[@aria-label='close']")).click();

    }
}
