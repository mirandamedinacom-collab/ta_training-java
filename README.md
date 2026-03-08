# ta_training-java
TA training 

#SWAG LABS LOGIN TEST AUTOMATION

##Project Description
This project contains automated tests for the login functionality of the Swag Labs web page.

###Swag Lab login page URL:
https://www.saucedemo.com/

###The automation framework is implemented using:
Selenium WebDriver
Java
JUnit
Assertions: Hamcrest
CSS locators
Cross browser execution (Chrome and Firefox)
The framework supports parametrized execution by using Data Providers 

##Test Scenarios
###UC1 - Login with empty credentials
Steps:
1- Navigate to the login page
2- Enter any credentials into username and password fields
3- Clear both input fields
4- Click the login button
Expected result:
Error message "Epic sadface: Username is required" should be displayed

###UC2 - Login without password
Steps:
1- Navigate to the login page
2- Enter any credentials into username and password fields
3- Clear the password input field
4- Click the login button
Expected result:
Error message "Epic sadface: Password is required" should be displayed

###UC3 - Succesfull login
Steps:
1- Navigate to the login page
2- Enter any credentials into username and password fields
3- Click the login button
Expected result:
The dashboard page should be displayed
The title f the page should be "Swag Labs"

###Accepted usernames
Any of the following usernames can be used for a succesfull login:
standard_user
locked_out_user
problem_user
performance_glitch_user
error_user
visual_user

###Password for all users:
secret_sauce


##Run tests with Maven





