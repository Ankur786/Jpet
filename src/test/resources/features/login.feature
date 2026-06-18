Feature: Login to SauceDemo
  Scenario Outline: Login with Credentials
    Given User is on SauceDemo Login page
    When User enters username as "<username>" and "<password>"
    And Click login button
    Then User should able to see "<result>"
    Examples:
      | username | password | result |
      | standard_user    | secret_sauce | pass   |