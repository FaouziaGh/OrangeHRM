
Feature: HomePage OrangeHRM

Scenario Outline: Access the pages of each menu on the homepage

Given User is logged in with the correct username "Admin" and correct password "admin123"

When User clic on the "<menu>"

Then The menu page is displayed "<menu>"

Examples:
|menu|
|Admin|
|PIM|
|Leave|
|Time|
|Recruitment|
|My Info|
|Performance|
|Dashboard|
|Directory|
|Maintenance|
|Claim|
|Buzz|