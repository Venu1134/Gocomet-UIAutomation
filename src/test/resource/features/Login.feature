Feature: Login

Scenario: Login with valid Credentials

Given user opens application
When user enters valid username and password
And clicks on login button
Then user should be on homepage

Scenario: Login with invalid credentials

Given user opens application
When user enters invalid username and password
And clicks on login button
Then error message should be displayed