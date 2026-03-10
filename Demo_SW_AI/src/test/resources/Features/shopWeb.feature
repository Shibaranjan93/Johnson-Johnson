Feature: Shop Web Login Feature

  Background:
    Given User is on login Page
      | username        | password |
      | srm93@gmail.com | srm93    |

  Scenario: Shop Web Login Test Scenario
 Given User is on Shop Web page
 When User gets the title of the page
 And page title should be "Sauce Demo"
