
Feature: OrangeHRM Login Page

Background:
Given admin is on login page

Scenario: Login with valid credentials

When admin enter correct username "Admin" and correct password "admin123"

Then admin is directed to home page that containes MSG "Dashboard"

Scenario: Login with Invalid  credentials

When admin enter incorrect username "testtest" and incorrect password "test123"

Then  admin is still on login page that contains message "Invalid credentials"


