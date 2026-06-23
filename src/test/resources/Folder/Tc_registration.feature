Feature: Registration functionality

Scenario: Successful registration form

Given user an Hotel Webpage
And click on the New Register here
When user enters the Username,password,confirmPassword,FullName,Email Address,Terms&conditions
And click on Register button
Then user will be Registered successfully