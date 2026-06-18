Feature: Login to OrangeHRMS
  Scenario Outline: login with credentials
    Given User is on HRMSLogin page
    When User enters username as "<username>" and "<password>"
    Then user should able to see "<result>"

    Examples:
      | username | password | result |
      | Admin    | admin123 | pass   |
      | admin    | test123  | fail   |