Feature: Google Search

  Scenario: Search for a keyword on Google
    Given I am on the Google homepage
    When I search for "Cucumber BDD"
    Then I should see results related to "Cucumber"
