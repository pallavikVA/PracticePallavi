package Stepdefination;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Joinnowpage;


public class joinnowStepdef {
	
	static WebDriver driver;
	Joinnowpage Joinnowpage = new Joinnowpage(driver);
	
	@Given("I open the DemoQA website")
	public void i_open_the_demo_qa_website() {
	   
	}

	@When("I click on the Join Now button")
	public void i_click_on_the_join_now_button() {
		Joinnowpage.clickonjoin();
	}

	@When("I click on the selenium traning")
	public void i_click_on_the_selenium_traning() throws Throwable {
		
		//System.out.print("pallavi clicked selenium traning ");
		//Joinnowpage.seleniumclick();
		//System.out.print("pallavi clicked twice selenium traning ");
	}

	@When("I click on gotoregister")
	public void i_click_on_gotoregister(String string) throws Throwable {
		Thread.sleep(2000);
		Joinnowpage.register();
	}

	@When("I click on the search button")
	public void i_click_on_the_search_button() {
	   
	}

	@Then("the search results should be displayed")
	public void the_search_results_should_be_displayed() {
	     
		
	}

}


