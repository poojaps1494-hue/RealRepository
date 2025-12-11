package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	public ProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Add Product']")
	private WebElement addProduct;
	
	@FindBy(name="productName")
	private WebElement productName;
	
	@FindBy(name="productCategory")
	private WebElement productCategory;
	
	@FindBy(name="quantity")
	private WebElement productQuantity;
	
	@FindBy(name="price")
	private WebElement productPrice;
	
	@FindBy(name="vendorId")
	private WebElement vendorId;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement addProductButton;

	public WebElement getAddProduct() {
		return addProduct;
	}

	public WebElement getProductName() {
		return productName;
	}

	public WebElement getProductCategory() {
		return productCategory;
	}

	public WebElement getProductQuantity() {
		return productQuantity;
	}

	public WebElement getProductPrice() {
		return productPrice;
	}

	public WebElement getVendorId() {
		return vendorId;
	}

	public WebElement getAddProductButton() {
		return addProductButton;
	}
	
	
	
}
