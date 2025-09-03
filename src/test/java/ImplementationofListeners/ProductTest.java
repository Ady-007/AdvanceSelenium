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
import POM.ProductPage;
import POM.HomePage;
import POM.loginPage;
import baseclass.BaseClass;

public class ProductTest extends BaseClass {
	@Test (groups = "Smoke")
	
    public void AddProduct() throws IOException, InterruptedException {
        // Utilities
        PropertiesFileUtility putil = new PropertiesFileUtility();
        ExcelFileUtility eutil = new ExcelFileUtility();
        JavaUtility jutil = new JavaUtility();
        WebDriverUtility wutil = new WebDriverUtility();
        HomePage hp = new HomePage(driver);

        // Fetch data
        String pname = eutil.toGetDataFromExcelFile("Product", 1, 2);
        String psize = eutil.toGetDataFromExcelFile("Product", 1, 3);
        String pprize = eutil.toGetDataFromExcelFile("Product", 1, 4);

        // Navigate to product
        hp.getProducts().click();
        Thread.sleep(2000);
        hp.getGetproduct().click();

        // Add product
        ProductPage ap = new ProductPage(driver);
        ap.getProdName().sendKeys(pname + jutil.toGetRandomNumber());
        ap.getQuantity().clear();
        ap.getQuantity().sendKeys(psize);
        ap.getPrice().clear();
        ap.getPrice().sendKeys(pprize);
        wutil.select(ap.getProdCategory(), 2);
        wutil.select(ap.getVendor(), 3);
        ap.getAddProdSubmitBtn().click();
        

        // Validation of toast message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement toastmsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']"))
        );

        
     // Close toast message
        driver.findElement(By.xpath("//button[@aria-label='close']")).click();
    }
}
