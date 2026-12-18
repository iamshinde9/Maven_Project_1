package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadProperties {

	Properties prop;

	public ReadProperties() {

		try {

			// Create Properties object
			prop = new Properties();

			// Read config.properties file
			FileInputStream fis = new FileInputStream(
					"C:\\Users\\Welcome\\git\\Maven_Project_1\\Maven_Project_1\\src\\test\\resources\\config.properties\\");

			// Load properties file
			prop.load(fis);

			fis.close();

		} catch (IOException e) {

			throw new RuntimeException("Unable to load properties file", e);
		}
	}

	// Get property value
	public String getProperty(String key) {

		return prop.getProperty(key);
	}
}

/*
// Step 1: Create Properties object
Properties prop = new Properties();

// Step 2: Read properties file
FileInputStream fis = new FileInputStream(
		"C:\\Users\\Welcome\\eclipse-workspace\\Maven_Project_1\\src\\test\\resources\\config.properties\\");

// Step 3: Load file
prop.load(fis);

// Step 4: Read values
String url = prop.getProperty("url");
String browser = prop.getProperty("browser");
String username = prop.getProperty("username");

// Step 5: Print values
System.out.println(url);
System.out.println(browser);
System.out.println(username);

fis.close();
*/