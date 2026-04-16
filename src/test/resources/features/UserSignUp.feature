Feature: User Sign Up

  Background:
    Given I am on the Sign Up page

  Scenario: User completes the User Sign Up form
    Then the user clicks on the User button
    And the user will enter username
    And the user will enter email
    And the user will enter mobile number
    And the user will enter password
    And the user will enter confirm password
    And the user clicks on the Sign Up button