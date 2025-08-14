package com.simplebooks.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.simplebooks.pojo.OrderRequest;
import com.simplebooks.utils.Constants;

public class OrderSteps {
    
    private final BaseSteps baseSteps = new BaseSteps();
    
    @When("I submit an order with book ID {int} and customer name {string}")
    public void i_submit_an_order_with_book_id_and_customer_name(int bookId, String customerName) {
        OrderRequest orderRequest = new OrderRequest();
        orderRequest.setBookId(bookId);
        orderRequest.setCustomerName(customerName);
        baseSteps.submitOrder(orderRequest);
    }
    
    @When("I attempt to submit an order without authorization with book ID {int} and customer name {string}")
    public void i_attempt_to_submit_an_order_without_authorization_with_book_id_and_customer_name(int bookId, String customerName) {
        OrderRequest orderRequest = new OrderRequest();
        orderRequest.setBookId(bookId);
        orderRequest.setCustomerName(customerName);
        baseSteps.submitOrderWithoutAuth(orderRequest);
    }
    
    @When("I update the order with customer name {string}")
    public void i_update_the_order_with_customer_name(String customerName) {
        String orderId = baseSteps.getOrderId();
        
        OrderRequest orderRequest = new OrderRequest();
        orderRequest.setCustomerName(customerName);
        baseSteps.updateOrder(orderId, orderRequest);
    }
    
    @When("I get the order details")
    public void i_get_the_order_details() {
        String orderId = baseSteps.getOrderId();
        baseSteps.getOrderDetails(orderId);
    }
    
    @When("I delete the order")
    public void i_delete_the_order() {
        String orderId = baseSteps.getOrderId();
        baseSteps.deleteOrder(orderId);
    }
    
    @Then("the order should be successfully created")
    public void the_order_should_be_successfully_created() {
        baseSteps.assertStatusCode(Constants.STATUS_CREATED);
        baseSteps.assertResponseContains(Constants.ORDER_ID);
    }
    
    @Then("the order should be successfully updated")
    public void the_order_should_be_successfully_updated() {
        baseSteps.assertStatusCode(Constants.STATUS_NO_CONTENT);
    }
    
    @Then("the order should be successfully deleted")
    public void the_order_should_be_successfully_deleted() {
        baseSteps.assertStatusCode(Constants.STATUS_NO_CONTENT);
    }
    
    @Then("the response should contain all required order fields")
    public void the_response_should_contain_all_required_order_fields() {
        baseSteps.assertResponseContains(Constants.ID);
        baseSteps.assertResponseContains(Constants.BOOK_ID);
        baseSteps.assertResponseContains(Constants.CUSTOMER_NAME);
        baseSteps.assertResponseContains(Constants.QUANTITY);
        baseSteps.assertResponseContains(Constants.TIMESTAMP);
    }
} 