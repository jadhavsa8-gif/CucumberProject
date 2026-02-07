@regression
Feature: RegesterAccount

Scenario: Successful Login with Valid Credentials

Given User Launch Chrome browser
When User opens URL "https://tutorialsninja.com/demo"
And User click on My Account link
And User click on Register link
Then Page Title should be "Register Account"
When User enters Personal Details
And click on Continue button
Then User can view confirmation message "Your Account Has Been Created!"

