Feature: Shop Web Login Feature

  Background:
    Given User is on login Page
      | username     | password     |
      | TST-JJC-Lab2 | Dalia2021#16 |

  Scenario: Shop Web Login Test Scenario
    Given User is on Shop Web page
    When User gets the title of the page
    And page title should be "Shopweb |Best Software Training Center in Bhubaneswar,Cuttack,Odisha,India| PHP Training|Web Designing Training|Web Development Training|Digital Marketing Training"
    
