package org.step;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionClass extends BaseClass {


	@Given("user an Hotel Webpage")
	public void user_an_hotel_webpage() {
		loadDriver();
		launchURL("https://adactinhotelapp.com/");
	    
	}
	@Given("click on the New Register here")
	public void click_on_the_new_register_here() {
		WebElement newuser = FindXpath("//a[text()='New User Register Here']");
		newuser.click();
	   
	}
	@When("user enters the Username,password,confirmPassword,FullName,Email Address,Terms&conditions")
	public void user_enters_the_username_password_confirm_password_full_name_email_address_terms_conditions() throws Exception {
		WebElement username = FindId("username");
		sendKeys(username, "AlbertEinstein");
		
		WebElement password = FindId("password");
		sendKeys(password, "Albert@123");
		
		WebElement confirmpassword = FindId("re_password");
		sendKeys(confirmpassword, "Albert@123");
		
		WebElement FullName = FindId("full_name");
		sendKeys(FullName, "AlbertEinstein.Jr");
		
		WebElement EmailAddress = FindId("email_add");
		sendKeys(EmailAddress, "manasabarakam19@gmail.com");
		
		Thread.sleep(10000);
		
		WebElement terms = FindId("tnc_box");
		terms.click();
	    
	}
	
	@When("click on Register button")
	public void click_on_register_button() {
	    WebElement register = FindId("Submit");
	    register.click();
	}
	
	@Then("user will be Registered successfully")
	public void user_will_be_registered_successfully() {
	    System.out.println("user has registered successfully");
	}



}
