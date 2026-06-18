Feature: SauceDemo Full Flow
  Scenario: Complete flow (Login , Add to cart and Logout)
    Given User is on SauceDemo Login page
    When User enters username as "standard_user" and "secret_sauce"
    And Click login button
    Then User should be logged in

    And User adds products to cart
    And User clicks on cart
    And User opens side menu
    And User clicks logout
    Then User should be on login page