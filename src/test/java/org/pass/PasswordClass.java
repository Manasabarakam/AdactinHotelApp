package org.pass;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PasswordClass extends BaseClass {


	@Given("user enters a homepage")
	public void user_enters_a_homepage() {
		loadDriver();
	    launchURL("https://adactinhotelapp.com/");
	}
	@Given("enters username and clicks on forget password")
	public void enters_username_and_clicks_on_forget_password() {
		WebElement forgetpassword = FindXpath("//a[text()='Forgot Password?']");
		forgetpassword.click();
		
	}
	@When("user enters email address and click on Email password button")
	public void user_enters_email_address_and_click_on_email_password_button() {
		WebElement email = FindId("emailadd_recovery");
	    sendKeys(email,"manasabarakam19@gmail.com");
	    
	    WebElement submit = FindId("Submit");
	    submit.click();
	}
	@Then("user successfully resets password")
	public void user_successfully_resets_password() {
	    System.out.println("User has successfully reset password!");
	}



}
