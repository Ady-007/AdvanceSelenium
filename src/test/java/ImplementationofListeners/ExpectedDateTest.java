package ImplementationofListeners;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class ExpectedDateTest extends BaseClass {
	@Test (groups = "Smoke")
	
    public void ExpectedDate() throws IOException {
        // Utilities
        PropertiesFileUtility putil = new PropertiesFileUtility();
        ExcelFileUtility eutil = new ExcelFileUtility();
        JavaUtility jutil = new JavaUtility();
        WebDriverUtility wutil = new WebDriverUtility();

        String campname = eutil.toGetDataFromExcelFile("Campaign", 1, 2);
        String size = eutil.toGetDataFromExcelFile("Campaign", 1, 3);
        String status = eutil.toGetDataFromExcelFile("Campaign", 1, 4);

        // Calculate expected date (30 days ahead)
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 30);
        Date futureDate = cal.getTime();
        SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
        String datereq = sim.format(futureDate);
        System.out.println("Expected Close Date: " + datereq);


        // Create Campaign
        HomePage hp = new HomePage(driver);
        hp.getCreatecampaign().click();

        CampaignPage cp = new CampaignPage(driver);
        cp.getCampaignNameTF().sendKeys(campname);
        cp.getTargetTF().sendKeys(size);
        wutil.passInput(driver, cp.getExpectedCloseDateTF(), datereq);
        cp.getCreateCampSubmitBtn().click();

        // Validation
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toastmsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']"))
        );

        String msg = toastmsg.getText();
        if (msg.contains("TYP12")) {
            System.out.println("Campaign is created with Expected Date");
        } else {
            System.out.println("Campaign creation failed");
        }

        //Close toast Message
        driver.findElement(By.xpath("//button[@aria-label='close']")).click();

    }
}
