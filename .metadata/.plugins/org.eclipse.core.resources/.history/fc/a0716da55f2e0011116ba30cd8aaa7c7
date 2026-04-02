package Webdrivermanagement;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverManagement  {

	public static WebDriver driver;

	public static void driverIntialization() {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://www.qa-practice.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public static void openurl() {
		String url = ConfigReader.getProperty("url");
		driver.get(url);
	}
}