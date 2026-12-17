
package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import page.LoginPage;

public class LoginTest extends BaseTest {

	// Valid Login Test
	@Test
	public void verifyValidLogin() {

		LoginPage login = new LoginPage(driver);

		login.login("standard_user", "secret_sauce");

		Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Valid login failed");
	}

	// Invalid Login Test
	@Test
	public void verifyInvalidLogin() {

		LoginPage login = new LoginPage(driver);

		login.login("invalid_user", "wrong_password");

		String actualMessage = login.getErrorMessage();

		Assert.assertTrue(actualMessage.contains("Username and password"), "Expected error message was not displayed");
	}

	// Logout Test
	@Test
	public void verifyLogout() {

		LoginPage login = new LoginPage(driver);

		login.login("standard_user", "secret_sauce");

		Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Login failed before logout");

		login.logout();

		Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"), "Logout failed");
	}
}
