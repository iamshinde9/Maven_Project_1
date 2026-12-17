package utility;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {

	public static void captureScreenshot(WebDriver driver, String testName) {

		try {

			// Step 1: Create Screenshots folder path
			Path folderPath = Paths.get(System.getProperty("user.dir"), "Screenshots");

			// Step 2: Create folder if it does not exist
			Files.createDirectories(folderPath);

			// Step 3: Convert WebDriver into TakesScreenshot
			TakesScreenshot ts = (TakesScreenshot) driver;

			// Step 4: Capture screenshot as a temporary file
			File source = ts.getScreenshotAs(OutputType.FILE);

			// Step 5: Create destination file
			File destination = folderPath.resolve(testName + ".png").toFile();

			// Step 6: Copy screenshot to destination
			FileHandler.copy(source, destination);

			System.out.println("Screenshot saved at: " + destination.getAbsolutePath());

		} catch (IOException e) {

			throw new RuntimeException("Screenshot capture failed: " + e.getMessage(), e);
		}
	}
}

/*
 * public void captureScreen(WebDriver driver, String fileName) throws
 * IOException {
 * 
 * TakesScreenshot ts = (TakesScreenshot) driver; // Step 1: Convert WebDriver
 * into TakesScreenshot File source = ts.getScreenshotAs(OutputType.FILE); //
 * Step 2: Capture Screenshot File destination = new
 * File(System.getProperty("user.dir")+ "/Screenshots/" + fileName + ".png" );
 * // Step 3: Specify Destination FileHandler.copy(source, destination); // Step
 * 4: Copy Screenshot System.out.println("Screenshot saved successfully"); }
 */