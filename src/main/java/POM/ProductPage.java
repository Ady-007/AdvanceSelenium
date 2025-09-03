package POM;

    import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class ProductPage {

	    public ProductPage(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath="//span[text()='Add Product']")
	    private WebElement addProdBtn;
	   
	    @FindBy(name="productName")
        private WebElement prodName;

	    @FindBy(name="productCategory") 
	    private WebElement prodCategory;

	    @FindBy(name="quantity") 
	    private WebElement quantity;

	    
	    @FindBy (name="price")
        private WebElement price;


	    public WebElement getAddProdBtn() {
			return addProdBtn;
		}

		public WebElement getProdName() {
			return prodName;
		}

		public WebElement getProdCategory() {
			return prodCategory;
		}

		public WebElement getQuantity() {
			return quantity;
		}

		public WebElement getPrice() {
			return price;
		}

		public WebElement getVendor() {
			return vendor;
		}

		public WebElement getAddProdSubmitBtn() {
			return addProdSubmitBtn;
		}

		@FindBy(name="vendorId")
          private WebElement vendor;

	    @FindBy(xpath="//button [contains (text(),'Add')]")
          private WebElement addProdSubmitBtn;

		
	    
	}
	

