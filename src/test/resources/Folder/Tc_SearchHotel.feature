Feature: Searching for hotels

Scenario: Searching Hotel Form functionality

Given user a enters a valid username and password and click on login button  
And user enters Location, Hotels, Room Type, Number of Rooms,Check In date, Check Out date, Adults per room and children per room 
When user clicks on Search button
Then user can successfully check for Hotels