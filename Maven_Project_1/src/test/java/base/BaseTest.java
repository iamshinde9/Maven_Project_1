
package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

	protected WebDriver driver;
	protected WebDriverWait wait;
	ReadProperties config = new ReadProperties();

	// String url = "https://www.saucedemo.com/";

	// Browser Setup
	@BeforeMethod
	public void setup() {

		try {

			driver = new ChromeDriver();

			driver.manage().window().maximize();

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));

			wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			driver.get(config.getProperty("url"));

		} catch (Exception e) {

			throw new RuntimeException("Browser setup failed: " + e.getMessage(), e);
		}
	}

	// Explicit Wait - Visibility
	protected WebElement waitForVisibility(By locator) {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	// Explicit Wait - Clickability
	protected WebElement waitForClickability(By locator) {

		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	// Get Driver for Listener
	public WebDriver getDriver() {

		return driver;
	}

	// Browser Teardown
	@AfterMethod(alwaysRun = true)
	public void tearDown() {

		if (driver != null) {
			driver.quit();
			//driver.quit();
		}
	}
}
