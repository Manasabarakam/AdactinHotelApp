package org.login;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPageClass extends BaseClass{



	@Given("user enters a login page")
	public void user_enters_a_login_page() {
		loadDriver();
	    launchURL("http://adactinhotelapp.com/HotelAppBuild2/index.php");
	    
	}
	@Given("enters a valid username and password")
	public void enters_a_valid_username_and_password() {
	   WebElement username = FindId("username");
	   sendKeys(username,"Keviandrews");
	   
	   WebElement password = FindId("password");
       sendKeys(password,"Kevin@1234");
       
	}

	@When("user clicks on Login button")
	public void user_clicks_on_login_button() {
	    WebElement Login = FindId("login");
	    Login.click();
	}
	@Then("user successfully enters the Homepage")
	public void user_successfully_enters_the_homepage() {
	    System.out.println("User successfully logged in to the page!");
	}



}
