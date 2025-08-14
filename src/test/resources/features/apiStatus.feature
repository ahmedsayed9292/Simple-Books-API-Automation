@Status
Feature: API Status

  Scenario: Get API status
    When I get the API status
    Then the response status code should be 200
    And the response status line should be "OK" 