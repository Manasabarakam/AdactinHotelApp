Feature: Payment Module Functionality

Scenario: Successful payment module

Given user enters a homepage and logins the page
And enters a valid firstname, lastname, Billing Address, Credit card No, Credit card Type, Expiry Date and CVV Number
When user click on BookNow button
Then user can pay successfully