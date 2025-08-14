@Orders
Feature: Orders API

  Scenario: Submit an order with authorization
    Given I have a client name and email
    When I register the client
    Then the response status code should be 201
    And the response should contain an accessToken
    Given I have a valid access token
    And I have a book ID 4
    When I submit an order with book ID 4 and customer name "RandomName"
    Then the response status code should be 201
    And the response should contain orderId
    And the response should have created true

  Scenario: Attempt to submit an order without authorization
    Given I have a book ID 1
    When I attempt to submit an order without authorization with book ID 1 and customer name "RandomName"
    Then the response status code should be 401
    And the response should contain error message "Missing Authorization header."

  Scenario: Attempt to submit an order for out-of-stock book
    Given I have a client name and email
    When I register the client
    Then the response status code should be 201
    And the response should contain an accessToken
    Given I have a valid access token
    And I have a book ID 2
    When I submit an order with book ID 2 and customer name "RandomName"
    Then the response status code should be 404
    And the response should contain error message "This book is not in stock. Try again later."

  Scenario: Get an order details
    Given I have a client name and email
    When I register the client
    Then the response status code should be 201
    And the response should contain an accessToken
    Given I have a valid access token
    And I have a book ID 1
    When I submit an order with book ID 1 and customer name "RandomName"
    Then the response status code should be 201
    And the response should contain orderId
    Given I have a valid access token
    And I have an order ID
    When I get the order details
    Then the response status code should be 200
    And the response should contain all required order fields

  Scenario: Update an order
    Given I have a client name and email
    When I register the client
    Then the response status code should be 201
    And the response should contain an accessToken
    Given I have a valid access token
    And I have a book ID 1
    When I submit an order with book ID 1 and customer name "RandomName"
    Then the response status code should be 201
    And the response should contain orderId
    Given I have a valid access token
    And I have an order ID
    When I update the order with customer name "Ahmed"
    Then the response status code should be 204
    And the order should be successfully updated

  Scenario: Delete an order
    Given I have a client name and email
    When I register the client
    Then the response status code should be 201
    And the response should contain an accessToken
    Given I have a valid access token
    And I have a book ID 1
    When I submit an order with book ID 1 and customer name "RandomName"
    Then the response status code should be 201
    And the response should contain orderId
    Given I have a valid access token
    And I have an order ID
    When I delete the order
    Then the response status code should be 204
    And the order should be successfully deleted

  Scenario: Attempt to Get an order details after deleted
    Given I have a client name and email
    When I register the client
    Then the response status code should be 201
    And the response should contain an accessToken
    Given I have a valid access token
    And I have a book ID 1
    When I submit an order with book ID 1 and customer name "RandomName"
    Then the response status code should be 201
    And the response should contain orderId
    Given I have a valid access token
    And I have an order ID
    When I delete the order
    Then the response status code should be 204
    And the order should be successfully deleted
    Given I have a valid access token
    And I have an order ID
    When I get the order details
    Then the response status code should be 404
    And the response should contain error message "No order with id"


    
