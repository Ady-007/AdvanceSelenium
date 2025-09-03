package ImplementationOfPOMandUtil;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import GenericUtility.ExcelFileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.PropertiesFileUtility;
import GenericUtility.WebDriverUtility;
import POM.ProductPage;
import POM.HomePage;
import POM.loginPage;

public class Product {
    public static void main(String[] args) throws IOException, InterruptedException {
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
        
        String pname = eutil.toGetDataFromExcelFile("Product", 1, 2);
        String psize = eutil.toGetDataFromExcelFile("Product", 1, 3);
        String pprize = eutil.toGetDataFromExcelFile("Product", 1, 4);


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

        // Navigate to product
        HomePage hp = new HomePage(driver);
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
        
        //Logout
        hp.getClosemsg().click();
        hp.getUserIcon().click();
        hp.getLogoutBtn().click();
        
    }
}
