package com.simplebooks.steps;

import com.simplebooks.pojo.GetBookResponse;
import io.restassured.response.Response;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class BookSteps {
    
    private final BaseSteps baseSteps = new BaseSteps();
    
    @When("I get list of books with type {string} and limit {int}")
    public void i_get_list_of_books_with_type_and_limit(String type, int limit) {
        baseSteps.getBooks(type, limit);
    }
    
    @When("I get list of books with type {string}")
    public void i_get_list_of_books_with_type(String type) {
        baseSteps.getBooks(type);
    }
    
    @When("I get the book by ID")
    public void i_get_the_book_by_id() {
        Integer bookId = baseSteps.getBookId();
        Response response = baseSteps.getBookDetails(bookId);
        GetBookResponse bookResponse = response.as(GetBookResponse.class);
        baseSteps.getTestContext().setBookResponse(bookResponse);
    }
    
    @Then("the response should contain {int} books")
    public void the_response_should_contain_books(int expectedCount) {
        GetBookResponse[] books = baseSteps.getTestContext().getBookListResponse();
        baseSteps.assertTrue(books.length == expectedCount,
                "Expected " + expectedCount + " books but got " + books.length);
    }
    
    @Then("all books in the response should have type {string}")
    public void all_books_in_the_response_should_have_type(String expectedType) {
        GetBookResponse[] books = baseSteps.getTestContext().getBookListResponse();
        for (GetBookResponse book : books) {
            baseSteps.assertTrue(book.getType().equalsIgnoreCase(expectedType),
                    "Expected book type " + expectedType + " but got " + book.getType());
        }
    }
    
    @Then("the response should contain book ID {int}")
    public void the_response_should_contain_book_id(int bookId) {
        GetBookResponse bookResponse = baseSteps.getTestContext().getBookResponse();
        baseSteps.assertTrue(bookResponse.getId() == bookId, "Book ID should match");
    }
    
    @Then("the response should contain all required book fields")
    public void the_response_should_contain_all_required_book_fields() {
        GetBookResponse bookResponse = baseSteps.getTestContext().getBookResponse();
        baseSteps.assertTrue(bookResponse.getId() != null, "Book ID should not be null");
        baseSteps.assertTrue(bookResponse.getName() != null, "Book name should not be null");
        baseSteps.assertTrue(bookResponse.getType() != null, "Book type should not be null");
        baseSteps.assertTrue(bookResponse.isAvailable(), "Book availability should not be null");
    }
} 