package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Dataprovider.dataprovider;
import Webdrivermanagement.WebDriverManagement;

public class Joinnowpage {

	
	static WebDriver driver;
		
		@FindBy (xpath="*//img[@class='banner-image']")
		WebElement joinNow;
		
		public void clickonjoin() {
			
			joinNow.click();
				}
		
		//@FindBy(xpath="(//*[@name='keyword'])[2]")
		//WebElement searchBox;
		
		
			@FindBy(xpath="(//a[text()='Selenium Training'])[1]")
			WebElement clickselenium;
			
		public void seleniumclick() throws Throwable {
			
			clickselenium.click();
       }
		
		@FindBy(xpath="//a[text()='Go To Registration ']")
				WebElement gotoresgister;
		
		public void register() throws Throwable {
			
			gotoresgister.click();
       }
		

		public Joinnowpage(WebDriver driver)
		{
			PageFactory.initElements(WebDriverManagement.driver, this);
		}
		
	
}
