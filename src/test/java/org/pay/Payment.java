package org.pay;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Payment extends BaseClass {

	@Given("user enters a homepage and logins the page")
	public void user_enters_a_homepage_and_logins_the_page() {
		loadDriver();
	    launchURL("https://adactinhotelapp.com/HotelAppBuild2/index.php");
	    
	    WebElement username = FindId("username");
		sendKeys(username,"Keviandrews");
		   
		WebElement password = FindId("password");
	    sendKeys(password,"Kevin@1234");
	       
	    WebElement Login = FindId("login");
		Login.click();
		
		WebElement dropdown = FindId("location");
		   
		   Select locationdropdown = new Select(dropdown);
		   
		   locationdropdown.selectByVisibleText("Melbourne");
		   
		   WebElement Hotels = FindId("hotels");
		   Select Hotelsdropdown = new Select(Hotels);
		   Hotelsdropdown.selectByVisibleText("Hotel Sunshine");
		   
		   WebElement Rooms = FindId("room_type");
		   Select Roomsdropdown = new Select(Rooms);
		   Roomsdropdown.selectByVisibleText("Super Deluxe");
		   
		   WebElement NoOfRooms = FindId("room_nos");
		   Select NoOfRoomsdropdown = new Select(NoOfRooms);
		   NoOfRoomsdropdown.selectByValue("3");
		   
		   WebElement CheckIn = FindId("datepick_in");
		   CheckIn.clear();
		   CheckIn.sendKeys("25/06/2026");
		   
		   WebElement CheckOut = FindId("datepick_out");
		   CheckOut.clear();
		   CheckOut.sendKeys("28/06/2026");
		   
		   WebElement AdultsPerRoom = FindId("adult_room");
		   Select AdultsPerRooomdropdown = new Select(AdultsPerRoom); 
		   AdultsPerRooomdropdown.selectByValue("2");
		   
		   WebElement ChildPerRoom = FindId("child_room");
		   Select ChildPerRoomdropdown = new Select(ChildPerRoom);
		   ChildPerRoomdropdown.selectByValue("2");
		   
		   WebElement search = FindId("Submit");
		    search.click();
		    
		    WebElement select = FindId("radiobutton_0");
		    select.click();
		    
		    WebElement continuebooking = FindId("continue");
		    continuebooking.click();
	}
	@Given("enters a valid firstname, lastname, Billing Address, Credit card No, Credit card Type, Expiry Date and CVV Number")
	public void enters_a_valid_firstname_lastname_billing_address_credit_card_no_credit_card_type_expiry_date_and_cvv_number() {
	    WebElement firstname = FindId("first_name");
	    sendKeys(firstname, "Andrews");
	    
	    WebElement lastname = FindId("last_name");
	    sendKeys(lastname, "Kevin");
	    
	    WebElement Address = FindId("address");
	    sendKeys(Address, "3701 Clay Products Dr\r\n"
	    		+ "City/Town	Anchorage\r\n"
	    		+ "State/Province/Region	Alaska\r\n"
	    		+ "Zip/Postal Code	99517\r\n"
	    		+ "Phone Number	(907) 677-0914\r\n"
	    		+ "Country	United States\r\n");
	    
	    WebElement CreditCard = FindId("cc_num");
	    sendKeys(CreditCard, "4242 4242 4242 4242");
	    
	    WebElement CardType = FindId("cc_type");
	    Select CardTypedropdown = new Select(CardType);
	    CardTypedropdown.selectByValue("VISA");
	    
	    WebElement month = FindId("cc_exp_month");
	    Select monthdropdown = new Select(month);
	    monthdropdown.selectByValue("5");
	    
	    WebElement year = FindId("cc_exp_year");
	    Select yeardropdown = new Select(year);
	    yeardropdown.selectByValue("2029");
	    
	    WebElement Cvv = FindId("cc_cvv");
	    sendKeys(Cvv,"283");
	    
	}
	@When("user click on BookNow button")
	public void user_click_on_book_now_button() {
	    WebElement booknow = FindId("book_now");
	    booknow.click();
	}
	@Then("user can pay successfully")
	public void user_can_pay_successfully() {
	   System.out.println("Booking done!");
	}



}
