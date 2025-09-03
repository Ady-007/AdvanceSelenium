package GenericUtility;
	
	import java.io.File;
	import java.io.IOException;
	import java.time.Duration;
	import java.util.Set;

	import org.openqa.selenium.*;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.io.FileHandler;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class WebDriverUtility {

	    // Wait for page to load (implicitly)
	    public void waitForPageToLoad(WebDriver driver) {
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    }

	    // Wait for visibility of an element (explicitly)
	    public void waitForVisibilityOfElement(WebDriver driver, WebElement element) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    // Switch to frame by index
	    public void switchToFrame(WebDriver driver, int index) {
	        driver.switchTo().frame(index);
	    }

	    // Switch to frame by name or ID
	    public void switchToFrame(WebDriver driver, String nameOrId) {
	        driver.switchTo().frame(nameOrId);
	    }

	    // Switch to frame by WebElement
	    public void switchToFrame(WebDriver driver, WebElement frameElement) {
	        driver.switchTo().frame(frameElement);
	    }

	    // Handle alert: accept
	    public void switchToAlertAndAccept(WebDriver driver) {
	        driver.switchTo().alert().accept();
	    }

	    // Handle alert: dismiss
	    public void switchToAlertAndDismiss(WebDriver driver) {
	        driver.switchTo().alert().dismiss();
	    }

	    // Handle alert: get text
	    public String switchToAlertAndGetText(WebDriver driver) {
	        return driver.switchTo().alert().getText();
	    }

	    // Handle alert: send keys
	    public void switchToAlertAndSendKeys(WebDriver driver, String text) {
	        driver.switchTo().alert().sendKeys(text);
	    }

	    // Select from drop-down by index
	    public void select(WebElement element, int index) {
	        Select sel = new Select(element);
	        sel.selectByIndex(index);
	    }

	    // Select from drop-down by value
	    public void select(WebElement element, String value) {
	        Select sel = new Select(element);
	        sel.selectByValue(value);
	    }

	    // Select from drop-down by visible text
	    public void select(String text, WebElement element) {
	        Select sel = new Select(element);
	        sel.selectByVisibleText(text);
	    }

	    // Mouse hover
	    public void mouseHoverOnWebElement(WebDriver driver, WebElement element) {
	        Actions act = new Actions(driver);
	        act.moveToElement(element).perform();
	    }

	    // Click using Actions
	    public void clickOnWebElement(WebDriver driver, WebElement element) {
	        Actions act = new Actions(driver);
	        act.moveToElement(element).click().perform();
	    }

	    // Double click using Actions
	    public void doubleClickOnWebElement(WebDriver driver, WebElement element) {
	        Actions act = new Actions(driver);
	        act.doubleClick(element).perform();
	    }

	    // Right click using Actions
	    public void rightClickOnWebElement(WebDriver driver, WebElement element) {
	        Actions act = new Actions(driver);
	        act.contextClick(element).perform();
	    }

	    // Pass input using Actions
	    public void passInput(WebDriver driver, WebElement element, String text) {
	        Actions act = new Actions(driver);
	        act.click(element).sendKeys(text).perform();
	    }

	    // Switch to any open window
	    public void switchToWindow(WebDriver driver) {
	        Set<String> allWindowIds = driver.getWindowHandles();
	        for (String id : allWindowIds) {
	            driver.switchTo().window(id);
	        }
	    }

	    // Take a screenshot
	    public void takeScreenshot(WebDriver driver, String fileName) throws IOException {
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File temp = ts.getScreenshotAs(OutputType.FILE);
	        File dest = new File("./errorshots/" + fileName + ".png");
	        FileHandler.copy(temp, dest);
	    }

	    // Scroll by x and y
	    public void toScrollBy(WebDriver driver, int x, int y) {
	        JavascriptExecutor jse = (JavascriptExecutor) driver;
	        jse.executeScript("window.scrollBy(" + x + "," + y + ")");
	    }
	}
