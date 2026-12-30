Feature: Login Successful
Scenario: Login Validation
Given user in login page
When user enters username and password
And user clicks on login button
Then user navigates to homepage
