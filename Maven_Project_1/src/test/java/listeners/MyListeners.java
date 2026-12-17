
package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import org.openqa.selenium.WebDriver;

import base.BaseTest;
import utility.Screenshot;


public class MyListeners implements ITestListener {

	// Test Started
	@Override
	public void onTestStart(ITestResult result) {

		System.out.println("TEST STARTED: " + result.getName());
	}

	// Test Passed
	@Override
	public void onTestSuccess(ITestResult result) {

		System.out.println("TEST PASSED: " + result.getName());
	}

	// Test Failed
	@Override
	public void onTestFailure(ITestResult result) {

		System.out.println("TEST FAILED: " + result.getName());

		Object instance = result.getInstance();

		if (instance instanceof BaseTest) {							//For explanation - https://chatgpt.com/s/t_6b23afac9e84819180b1282049319a11

			BaseTest testClass = (BaseTest) instance;

			WebDriver driver = testClass.getDriver();

			if (driver != null) {

				Screenshot.captureScreenshot(driver, result.getMethod().getMethodName());
			}
		}
	}

	// Test Skipped
	@Override
	public void onTestSkipped(ITestResult result) {

		System.out.println("TEST SKIPPED: " + result.getName());
	}
}
