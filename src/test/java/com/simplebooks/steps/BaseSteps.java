package com.simplebooks.steps;

import com.simplebooks.base.TestBase;
import com.simplebooks.utils.TestContext;
import com.simplebooks.utils.AssertionHelper;
import com.simplebooks.utils.Constants;
import io.restassured.response.Response;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class BaseSteps extends TestBase {

    //Test context methods
    protected TestContext getTestContext() {
        return testContext;
    }

    protected void setResponse (Response response) {
        testContext.setResponse(response);
    }

    protected Response getResponse() {
        return testContext.getResponse();
    }

    protected void setAccessToken (String accessToken) {
        testContext.setAccessToken(accessToken);
    }

    protected String getAccessToken () {
        return testContext.getAccessToken();
    }

    protected void setOrderId (String orderId) {
        testContext.setOrderId(orderId);
    }

    protected String getOrderId() {
        return testContext.getOrderId();
    }

    protected void setBookId (Integer bookId) {
        testContext.setBookId(bookId);
    }

    protected Integer getBookId() {
        return testContext.getBookId();
    }



    //ِِAssertion methods
    protected void assertStatusCode (int expectedStatusCode) {
        AssertionHelper.assertStatusCode(getResponse(), expectedStatusCode);
    }

    protected void assertResponseContains (String expectedText) {
        AssertionHelper.assertResponseContains(getResponse(), expectedText);
    }

    protected void assertTrue (boolean condition, String message) {
        AssertionHelper.assertTrue(condition, message);
    }

    //Shared API methods
    protected Response registerClient (Object request) {
        logStep("Registering client");
        Response response = super.registerClient(request);
        setResponse(response);
        
        //Store access token
        if (response.getStatusCode() == Constants.STATUS_CREATED) {
            String accessToken = super.getAccessToken(response);
            if (accessToken != null && !accessToken.isEmpty()) {
                setAccessToken(accessToken);
            }
        }
        
        return response;
    }

    protected Response submitOrder (Object request) {
        logStep("Submitting order");
        String accessToken = getAccessToken();
        assertTrue(accessToken != null && !accessToken.isEmpty(), "Access token is required for submitting order");
        Response response = super.submitOrder(request, accessToken);
        setResponse(response);
        
        //Store order ID
        if (response.getStatusCode() == Constants.STATUS_CREATED) {
            String orderId = super.getOrderID(response);
            if (orderId != null && !orderId.isEmpty()) {
                setOrderId(orderId);
            }
        }
        
        return response;
    }

    protected Response submitOrderWithoutAuth (Object request) {
        logStep("Submitting order without authorization");
        Response response = super.submitOrderWithoutAuth(request);
        setResponse(response);
        return response;
    }

    protected Response getOrderDetails (String orderId) {
        logStep("Getting order details");
        String accessToken = getAccessToken();
        assertTrue(accessToken != null && !accessToken.isEmpty(), "Access token is required for getting order details");
        Response response = super.getOrderDetails(orderId, accessToken);
        setResponse(response);
        return response;
    }

    protected Response updateOrder (String orderId, Object request) {
        logStep("Updating order");
        String accessToken = getAccessToken();
        assertTrue(accessToken != null && !accessToken.isEmpty(), "Access token is required for updating order");
        Response response = super.updateOrder(orderId, request, accessToken);
        setResponse(response);
        return response;
    }

    protected Response deleteOrder (String orderId) {
        logStep("Deleting order");
        String accessToken = getAccessToken();
        assertTrue(accessToken != null && !accessToken.isEmpty(), "Access token is required for deleting order");
        Response response = super.deleteOrder(orderId, accessToken);
        setResponse(response);
        return response;
    }

    protected Response getBooks (String type, int limit) {
        logStep("Getting books");
        Response response = super.getBooks(type, limit);
        setResponse(response);
        return response;
    }

    protected Response getBooks (String type) {
        logStep("Getting books");
        Response response = super.getBooks(type, 10); // Default limit
        setResponse(response);
        return response;
    }

    protected Response getBookDetails (int bookId) {
        logStep("Getting book");
        Response response = super.getBookDetails(bookId);
        setResponse(response);
        return response;
    }

    protected Response getApiStatus() {
        logStep("Getting API status");
        Response response = super.getApiStatus();
        setResponse(response);
        return response;
    }

    //Common step definitions
    @Given("I have a valid access token")
    public void i_have_a_valid_access_token() {
        String accessToken = getAccessToken();
        if (accessToken == null || accessToken.isEmpty()) {
            logStep("No access token found, will use unauthenticated request");
        }
    }

    @Given("I have an order ID")
    public void i_have_an_order_id() {
        String orderId = getOrderId();
        assertTrue(orderId != null && !orderId.isEmpty(), "Order ID should not be null");
    }

    @Given("I have a book ID {int}")
    public void i_have_a_book_id (int bookId) {
        setBookId(bookId);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be (int statusCode) {
        assertStatusCode(statusCode);
    }
    
    @Then("the response should contain error message {string}")
    public void the_response_should_contain_error_message (String errorMessage) {
        assertResponseContains(errorMessage);
    }
    
    @Then("the response should contain orderId")
    public void the_response_should_contain_order_id() {
        assertResponseContains(Constants.ORDER_ID);
    }
    
    @Then("the response should have created true")
    public void the_response_should_have_created_true() {
        assertResponseContains("\"created\":true");
    }
} 