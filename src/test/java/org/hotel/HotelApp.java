package org.hotel;

import java.time.Duration;

import org.base.BaseClass;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HotelApp extends BaseClass{


	@Given("user enters a valid username and password and clicks on Login button")
	public void user_enters_a_valid_username_and_password_and_clicks_on_login_button() {
	    loadDriver();
	    launchURL("https://adactinhotelapp.com/HotelAppBuild2/");
	    
	    WebElement username = FindId("username");
	    sendKeys(username, "Keviandrews");
	    
	    WebElement password = FindId("password");
	    sendKeys(password, "Kevin@1234");
	    
	    WebElement Login = FindId("login");
	    Login.click();
	}
	@Given("user enters Location, Hotels, Room Type, Number of Rooms,Check In date, Check Out date, Adults per room and children per room")
	public void user_enters_location_hotels_room_type_number_of_rooms_check_in_date_check_out_date_adults_per_room_and_children_per_room() {
	    WebElement Location = FindId("location");
	    Select locdropdown = new Select(Location);
	    locdropdown.selectByVisibleText("Adelaide");
	    
	    WebElement hotel = FindId("hotels");
	    Select hoteldropdown = new Select(hotel);
	    hoteldropdown.selectByVisibleText("Hotel Hervey");
	    
	    WebElement room = FindId("room_type");
	    Select roomdropdown = new Select(room);
	    roomdropdown.selectByVisibleText("Deluxe");
	    
	    WebElement roomno = FindId("room_nos");
	    Select roomnodropdown = new Select(roomno);
	    roomnodropdown.selectByValue("4");
	    
	    WebElement datein = FindId("datepick_in");
	    datein.clear();
	    sendKeys(datein, "22/06/2026");
	    
	    WebElement dateout = FindId("datepick_out");
	    dateout.clear();
	    sendKeys(dateout, "25/06/2026");
	    
	    WebElement room1 = FindId("adult_room");
	    Select roomsdropdown = new Select(room1);
	    roomsdropdown.selectByValue("4");
	    
	    WebElement child = FindId("child_room");
	    Select childdropdown = new Select(child);
	    childdropdown.selectByValue("2");
	}
	@When("user clicks on Search button and click on continue button")
	public void user_clicks_on_search_button_and_click_on_continue_button() {
	    WebElement search = FindId("Submit");
	    search.click();

	    WebElement radio = FindId("radiobutton_0");
	    radio.click();
	    
	    WebElement contbtn = FindId("continue");
	    contbtn.click();
	}
	@When("enters a valid firstname, lastname, Billing Address, Credit card No, Credit card Type, Expiry Date and CVV Number")
	public void enters_a_valid_firstname_lastname_billing_address_credit_card_no_credit_card_type_expiry_date_and_cvv_number() {
	   WebElement fname = FindId("first_name");
	   sendKeys(fname, "Kevin");
	   
	   WebElement lname = FindId("last_name");
	   sendKeys(lname, "Adrews");
	   
	   WebElement address = FindId("address");
	   sendKeys(address, "132 Rock Avenue, Enclave, Newyork, US");
	   
	   WebElement credit = FindId("cc_num");
	   sendKeys(credit, "4242424242424242");
	   
	   WebElement Ctype = FindId("cc_type");
	   Select Ctypedropdown = new Select(Ctype);
	   Ctypedropdown.selectByVisibleText("Master Card");
	   
	   WebElement month = FindId("cc_exp_month");
	   Select monthdropdown = new Select(month);
	   monthdropdown.selectByValue("10");
	   
	   WebElement year = FindId("cc_exp_year");
	   Select yeardropdown = new Select(year);
	   yeardropdown.selectByValue("2029");
	   
	   WebElement Cvv = FindId("cc_cvv");
	   sendKeys(Cvv, "584");
	}
	@When("user click on BookNow button and redirects to page and click on MyIternity button")
	public void user_click_on_book_now_button_and_redirects_to_page_and_click_on_my_iternity_button() {
		
		WebElement booknow = FindId("book_now");
	    booknow.click();
	    
	    
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
	    WebElement itinerary = wait.until(ExpectedConditions.elementToBeClickable(By.id("my_itinerary")));
	    itinerary.click();
	    
	}
	@Then("user can select orderID and Cancel the selected Hotel")
	public void user_can_select_order_id_and_cancel_the_selected_hotel() {
	 
		WebElement cancel = FindId("btn_id_1602195");
		cancel.click();
		
		Alert alert = driver.switchTo().alert();
		String alertText = alert.getText();
		System.out.println("Alert Text is: " + alertText);
		alert.accept();
		
		WebElement message = FindId("search_result_error");
		String messagetext = message.getText();
		System.out.println("Booking message: " + messagetext);
		
		WebElement Logout = FindId("logout");
		Logout.click();
		
		System.out.println("You have successfully logged out is displayed");
	}



}
