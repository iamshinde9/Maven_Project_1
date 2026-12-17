
package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	WebDriver driver;
	WebDriverWait wait;

	// Login Page Elements
	@FindBy(id = "user-name")
	WebElement usernameField;

	@FindBy(id = "password")
	WebElement passwordField;

	@FindBy(id = "login-button")
	WebElement loginButton;

	@FindBy(css = "[data-test='error']")
	WebElement errorMessage;

	// Menu and Logout Elements
	@FindBy(id = "react-burger-menu-btn")
	WebElement menuButton;

	@FindBy(id = "logout_sidebar_link")
	WebElement logoutLink;

	// Constructor
	public LoginPage(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Login Method
	public void login(String username, String password) {

		wait.until(ExpectedConditions.visibilityOf(usernameField));

		usernameField.sendKeys(username);

		passwordField.sendKeys(password);

		loginButton.click();
	}

	// Get Error Message
	public String getErrorMessage() {

		return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
	}

	// Logout Method
	public void logout() {

		wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();

		wait.until(ExpectedConditions.visibilityOf(logoutLink)).click();
	}
}
