@Clients
Feature: Clients API

  Scenario: Register a new client
    Given I have a client name and email
    When I register the client
    Then the response status code should be 201
    And the response should contain an accessToken

  Scenario: Attempt to register with an already registered client
    Given I have a registered client name "RandomName" and email "unique_test_user_12345@gmail.com"
    When I register the client
    Then the response status code should be 409
    And the response should contain error message "API client already registered. Try a different email."