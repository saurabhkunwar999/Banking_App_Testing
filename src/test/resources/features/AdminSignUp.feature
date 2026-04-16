Feature: Admin Sign Up

  Background:
    Given I am on the Sign Up page

  Scenario: Admin completes the Admin Sign Up form
    Then the user clicks on the Admin button
    And the user will enter username
    And the user will select country
    And the user will select bank name
    And the user will enter email
    And the user will enter admin password
    And the user clicks on the Sign Up button