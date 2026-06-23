package org.search;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchHotel extends BaseClass {
	

	@Given("user a enters a valid username and password and click on login button")
	public void user_a_enters_a_valid_username_and_password_and_click_on_login_button() {
		 	loadDriver();
		    launchURL("https://adactinhotelapp.com/HotelAppBuild2/index.php");
		    
		    WebElement username = FindId("username");
			sendKeys(username,"Keviandrews");
			   
			WebElement password = FindId("password");
		    sendKeys(password,"Kevin@1234");
		       
		    WebElement Login = FindId("login");
			Login.click();
	}

	@Given("user enters Location, Hotels, Room Type, Number of Rooms,Check In date, Check Out date, Adults per room and children per room")
	public void user_enters_location_hotels_room_type_number_of_rooms_check_in_date_check_out_date_adults_per_room_and_children_per_room() {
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
	   
	}
	@When("user clicks on Search button")
	public void user_clicks_on_search_button() {
	    WebElement search = FindId("Submit");
	    search.click();
	    
	    WebElement select = FindId("radiobutton_0");
	    select.click();
	    
	    WebElement continuebooking = FindId("continue");
	    continuebooking.click();

	}
	@Then("user can successfully check for Hotels")
	public void user_can_successfully_check_for_hotels() {
	    System.out.println("Successfully Searched for Hotel");
	}



}
