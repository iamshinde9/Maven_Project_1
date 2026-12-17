
package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import page.LoginPage;
import page.ProductPage;
import page.CartPage;

public class ProductTest extends BaseTest {

	// Verify Product Listing
	@Test
	public void verifyProductListing() {

		LoginPage login = new LoginPage(driver);

		login.login("standard_user", "secret_sauce");

		ProductPage product = new ProductPage(driver);

		Assert.assertTrue(product.getProductCount() > 0, "Products are not displayed");
	}

	// Verify Product Details
	@Test
	public void verifyProductDetails() {

		LoginPage login = new LoginPage(driver);

		login.login("standard_user", "secret_sauce");

		ProductPage product = new ProductPage(driver);

		String expectedProduct = "Sauce Labs Backpack";

		product.openProduct(expectedProduct);

		String actualProduct = product.getProductDetailsName();

		Assert.assertEquals(actualProduct, expectedProduct, "Product details do not match");
	}

	// Verify Product Sorting
	@Test
	public void verifyProductSorting() {

		LoginPage login = new LoginPage(driver);

		login.login("standard_user", "secret_sauce");

		ProductPage product = new ProductPage(driver);

		product.sortProducts("Price (low to high)");

		Assert.assertTrue(product.getProductCount() > 0, "Product sorting failed");
	}

	// Verify Add to Cart
	@Test
	public void verifyAddToCart() {

		LoginPage login = new LoginPage(driver);

		login.login("standard_user", "secret_sauce");

		ProductPage product = new ProductPage(driver);

		product.addProductToCart("Sauce Labs Backpack");

		product.openCart();

		CartPage cart = new CartPage(driver);

		Assert.assertEquals(cart.getCartItemCount(), 1, "Product was not added to cart");
	}
}
