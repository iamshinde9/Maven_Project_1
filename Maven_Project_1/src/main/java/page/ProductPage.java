
package page;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

	WebDriver driver;
	WebDriverWait wait;

	// Product List
	@FindBy(className = "inventory_item")
	List<WebElement> products;

	@FindBy(className = "inventory_item_name")
	List<WebElement> productNames;

	// Sorting Dropdown
	@FindBy(className = "product_sort_container")
	WebElement sortDropdown;

	// Cart Icon
	@FindBy(className = "shopping_cart_link")
	WebElement cartIcon;

	// Product Details Page
	@FindBy(className = "inventory_details_name")
	WebElement productDetailsName;

	// Constructor
	public ProductPage(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Get Total Number of Products
	public int getProductCount() {

		wait.until(ExpectedConditions.visibilityOfAllElements(products));

		return products.size();
	}

	// Get All Product Names
	public List<String> getProductNames() {

		wait.until(ExpectedConditions.visibilityOfAllElements(productNames));

		List<String> names = new ArrayList<>();

		for (WebElement product : productNames) {
			names.add(product.getText());
		}

		return names;
	}

	// Sort Products
	public void sortProducts(String visibleText) {

		wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));

		Select select = new Select(sortDropdown);

		select.selectByVisibleText(visibleText);
	}

	// Open Product Details
	public void openProduct(String productName) {

		By product = By.xpath("//div[contains(@class,'inventory_item_name') and text()='" + productName + "']");

		wait.until(ExpectedConditions.elementToBeClickable(product)).click();
	}

	// Get Product Details Name
	public String getProductDetailsName() {

		return wait.until(ExpectedConditions.visibilityOf(productDetailsName)).getText();
	}

	// Add Product to Cart
	public void addProductToCart(String productName) {

		By addToCartButton = By.xpath("//div[contains(@class,'inventory_item')]"
				+ "[.//div[contains(@class,'inventory_item_name') and text()='" + productName + "']]//button");

		wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
	}

	// Open Cart Page
	public void openCart() {

		wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
	}
}
