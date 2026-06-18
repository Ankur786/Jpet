Feature: JPet Register and Login

  Scenario: Register and Login Flow
    Given user is on home page
    When user goes to register page
    And user completes registration
    And user navigates to login page
    And user performs login
    Then user should see login success