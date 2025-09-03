package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ToReadDatafromProperties {

    public static void main(String [] args) throws IOException {

    	//create object of Java representation file
    	FileInputStream fis=new FileInputStream("C:\\Users\\51010343\\eclipse-workspace_Advance_Final\\NinzaCRMFinal\\ConfidData\\CommonData.properties");
    	
    	//create object  of properties file
    	Properties prop=new Properties();
    	//load keys
    	prop.load(fis);
    	//get properties
    	String BROWSER = prop.getProperty("browser");
    	String URL = prop.getProperty("url");
    	String USERNAME = prop.getProperty("username");
    	String PASSWORD = prop.getProperty("password");
    	System.out.println(BROWSER);
    	System.out.println(URL);
    	System.out.println(USERNAME);
    	System.out.println(PASSWORD);
    	WebDriver driver=null;
    	if(BROWSER.equals("edge"))
    	{
    	driver=new EdgeDriver();
    	}
    	else if(BROWSER.equals("chrome"))
    	{
    	driver=new ChromeDriver();
    	}
    	else
    	{
    	 if(BROWSER.equals("firefox"))
    	driver=new FirefoxDriver();
    	}
    	
    	//Actual script
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait (Duration.ofSeconds(10));
    	driver.get(URL);
    	driver.findElement(By.id("username")).sendKeys (USERNAME);
    	driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
    	driver.findElement(By.xpath("//button[text()='Sign In']")).click();   
    	
    }
}


