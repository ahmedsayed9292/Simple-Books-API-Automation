@Books
Feature: Books API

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





