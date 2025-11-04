@smoke @login

Feature: User Login feature
  Scenario: User should log in successfully
    Given User is on homepage
    When User clicks on login button on Homepage
    And User enters email "jashgilitwala324re423@gmail.com" and password "abcd@1234"
    And user clicks on Login button
    Then User should log in successfully