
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
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

	WebDriver driver;
	WebDriverWait wait;

	// Cart Items
	@FindBy(className = "cart_item")
	List<WebElement> cartItems;

	@FindBy(className = "inventory_item_name")
	List<WebElement> productNames;

	@FindBy(className = "cart_quantity")
	List<WebElement> productQuantities;

	// Continue Shopping Button
	@FindBy(id = "continue-shopping")
	WebElement continueShoppingButton;

	// Checkout Button
	@FindBy(id = "checkout")
	WebElement checkoutButton;

	// Constructor
	public CartPage(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Get Cart Item Count
	public int getCartItemCount() {

		return cartItems.size();
	}

	// Get Product Names from Cart
	public List<String> getCartProductNames() {

		List<String> names = new ArrayList<>();

		for (WebElement product : productNames) {
			names.add(product.getText());
		}

		return names;
	}

	// Get Product Quantities
	public List<String> getProductQuantities() {

		List<String> quantities = new ArrayList<>();

		for (WebElement quantity : productQuantities) {
			quantities.add(quantity.getText());
		}

		return quantities;
	}

	// Remove Product from Cart
	public void removeProduct(String productName) {

		By removeButton = By.xpath("//div[contains(@class,'cart_item')]"
				+ "[.//div[contains(@class,'inventory_item_name') and text()='" + productName + "']]//button");

		wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
	}

	// Continue Shopping
	public void continueShopping() {

		wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton)).click();
	}

	// Click Checkout
	public void clickCheckout() {

		wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
	}
}
