Feature: Add to cart
  Background:
    Given User is on SauceDemo Login page
    When User enters username as "standard_user" and "secret_sauce"
    And Click login button

  Scenario: Items add to cart
    When User clicked on Add to cart button
    Then Product should be added to cart