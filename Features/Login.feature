@sanity
Feature: Login

Scenario: Successful Login with Valid Credentials

Given User Launch Chrome browser
When User opens URL "https://tutorialsninja.com/demo"
And User click on My Account link
And User click on Login link
And User enters Email as "Shubhamj@gmail.com" and Password "Jadhav@2412"
And Click on Login button
Then Page Title should be "My Account"
When User click on Log out Link
Then Page Title should be "Account Logout"
