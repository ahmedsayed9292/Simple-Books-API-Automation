@EndToEnd
Feature: End To End API Scenario

  Scenario: Get API status
    When I get the API status
    Then the response status code should be 200
    And the response status line should be "OK"

  Scenario: Get list of books with valid type "fiction"
    When I get list of books with type "fiction" and limit 4
    Then the response status code should be 200
    And all books in the response should have type "fiction"
    And the response should contain 4 books

  Scenario: Get list of books with valid type "non-fiction"
    When I get list of books with type "non-fiction" and limit 2
    Then the response status code should be 200
    And all books in the response should have type "non-fiction"
    And the response should contain 2 books

  Scenario: Attempt to get list of books with invalid type
    When I get list of books with type "coding"
    Then the response status code should be 400
    And the response should contain error message "Invalid value for query parameter 'type'"

  Scenario: Get a single book details
    Given I have a book ID 1
    When I get the book by ID
    Then the response status code should be 200
    And the response should contain book ID 1
    And the response should contain all required book fields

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