package Hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Webdrivermanagement.WebDriverManagement;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
public class hooks {

	public static WebDriver driver; 
	@Before
	public void setUp() {
		WebDriverManagement.driverIntialization (); // launches browser, maximizes, sets implicit wait
	
		
		WebDriverManagement.openurl(); // navigates to URL from config
		System.out.println("Browser launched and URL opened");
	}

	/*@After
	public void tearDown() {
		WebDriver driver = WebDriverManagement.driver;
		if (driver != null) {
			driver.quit();
			WebDriverManagement.driver = null; // prevent stale reference
			System.out.println("Browser closed");
		}*/
	
}
