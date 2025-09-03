package ImplementationOfPOMandUtil;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import GenericUtility.ExcelFileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.PropertiesFileUtility;
import GenericUtility.WebDriverUtility;
import POM.CampaignPage;
import POM.HomePage;
import POM.loginPage;

public class ExpectedDate {
    public static void main(String[] args) throws IOException {
        // Utilities
        PropertiesFileUtility putil = new PropertiesFileUtility();
        ExcelFileUtility eutil = new ExcelFileUtility();
        JavaUtility jutil = new JavaUtility();
        WebDriverUtility wutil = new WebDriverUtility();

        // Fetch data
        String BROWSER = putil.toGetDataFromPropertiesFile("Browser");
        String URL = putil.toGetDataFromPropertiesFile("Url");
        String USERNAME = putil.toGetDataFromPropertiesFile("Username");
        String PASSWORD = putil.toGetDataFromPropertiesFile("Password");

        String campname = eutil.toGetDataFromExcelFile("Campaign", 1, 2);
        String size = eutil.toGetDataFromExcelFile("Campaign", 1, 3);
        String status = eutil.toGetDataFromExcelFile("Campaign", 1, 4);


        // Launch browser
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        wutil.waitForPageToLoad(driver);

        // Login
        driver.get(URL);
        loginPage lp = new loginPage(driver);
        lp.getUN().sendKeys(USERNAME);
        lp.getPW().sendKeys(PASSWORD);
        lp.getloginbtn().click();

        // Calculate expected date (30 days ahead)
        Date date = new Date();
        SimpleDateFormat sim = new SimpleDateFormat("MM-dd-YYYY");
        Calendar cal = sim.getCalendar();
        cal.add(Calendar.DAY_OF_MONTH, 30);
        String datereq = sim.format(cal.getTime());

        // Create Campaign
        HomePage hp = new HomePage(driver);
        hp.getCreatecampaign().click();

        CampaignPage cp = new CampaignPage(driver);
        cp.getCampaignNameTF().sendKeys(campname + jutil.toGetRandomNumber());
        cp.getTargetTF().sendKeys(size);
        wutil.passInput(driver, cp.getExpectedCloseDateTF(), datereq);
        cp.getCreateCampSubmitBtn().click();

        // Validation
        WebElement toast = driver.findElement(By.xpath("//div[@role='alert']"));
        wutil.waitForVisibilityOfElement(driver, toast);
        String msg = toast.getText();
        if (msg.contains(campname)) {
            System.out.println("Campaign is created with Expected Date");
        } else {
            System.out.println("Campaign creation failed");
        }

        driver.findElement(By.xpath("//button[@aria-label='close']")).click();

        // Logout
        hp.getUserIcon().click();
        hp.getLogoutBtn().click();
    }
}
