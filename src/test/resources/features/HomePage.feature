Feature: Home Page

  Scenario: Verify elements on Home Page
    Given I am on the Home Page
    Then the title should be displayed
    And the About button should be displayed
    And the Sign Up button should be displayed
    And the Sign In button should be displayed