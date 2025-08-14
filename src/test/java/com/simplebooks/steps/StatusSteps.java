package com.simplebooks.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StatusSteps {
    
    private final BaseSteps baseSteps = new BaseSteps();
    
    @When("I get the API status")
    public void i_get_the_api_status() {
        baseSteps.getApiStatus();
    }
    
    @Then("the response status line should be {string}")
    public void the_response_status_line_should_be(String statusLine) {
        baseSteps.assertResponseContains(statusLine);
    }
} 