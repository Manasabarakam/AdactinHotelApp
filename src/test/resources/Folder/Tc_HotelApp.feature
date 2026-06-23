Feature: Successful HotelApp 

Scenario: Successful Hotel App

Given user enters a valid username and password and clicks on Login button
And user enters Location, Hotels, Room Type, Number of Rooms,Check In date, Check Out date, Adults per room and children per room 
When user clicks on Search button and click on continue button
And enters a valid firstname, lastname, Billing Address, Credit card No, Credit card Type, Expiry Date and CVV Number
And user click on BookNow button and redirects to page and click on MyIternity button
Then user can select orderID and Cancel the selected Hotel
