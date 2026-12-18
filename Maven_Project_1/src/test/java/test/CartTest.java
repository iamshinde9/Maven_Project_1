
package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import base.BaseTest;
import page.LoginPage;
import page.ProductPage;
import page.CartPage;

public class CartTest extends BaseTest {

	// Verify Cart Contents
	@Test
	public void verifyCartContents() {

		LoginPage login = new LoginPage(driver);

		login.login("standard_user", "secret_sauce");

		ProductPage product = new ProductPage(driver);

		product.addProductToCart("Sauce Labs Backpack");

		product.openCart();

		CartPage cart = new CartPage(driver);

		List<String> cartProducts = cart.getCartProductNames();

		Assert.assertTrue(cartProducts.contains("Sauce Labs Backpack"), "Expected product is not present in cart");
	}

	// Verify Product Quantity
	@Test
	public void verifyProductQuantity() {

		LoginPage login = new LoginPage(driver);

		login.login("standard_user", "secret_sauce");

		ProductPage product = new ProductPage(driver);

		product.addProductToCart("Sauce Labs Backpack");

		product.openCart();

		CartPage cart = new CartPage(driver);

		List<String> quantities = cart.getProductQuantities();

		Assert.assertEquals(quantities.get(0), "1", "Product quantity is incorrect");
	}

	// Verify Remove Product
	@Test
	public void verifyRemoveProduct() {
//syso
		LoginPage login = new LoginPage(driver);

		login.login("standard_user", "secret_sauce");

		ProductPage product = new ProductPage(driver);

		product.addProductToCart("Sauce Labs Backpack");

		product.addProductToCart("Sauce Labs Bike Light");

		product.openCart();

		CartPage cart = new CartPage(driver);

		cart.removeProduct("Sauce Labs Backpack");

		Assert.assertEquals(cart.getCartItemCount(), 1, "Product was not removed from cart");

		Assert.assertFalse(cart.getCartProductNames().contains("Sauce Labs Backpack"),
				"Removed product is still present in cart");
	}
}
