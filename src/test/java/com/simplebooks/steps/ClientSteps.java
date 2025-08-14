package com.simplebooks.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import com.simplebooks.pojo.RegisterClientRequest;
import com.simplebooks.utils.Constants;
import com.simplebooks.utils.DataGenerator;

public class ClientSteps {
    
    private final BaseSteps baseSteps = new BaseSteps();
    
    @Given("I have a client name and email")
    public void i_have_a_client_name_and_email() {
        RegisterClientRequest request = new RegisterClientRequest();
        request.setClientName(DataGenerator.generateFirstName());
        request.setClientEmail(DataGenerator.generateUniqueEmail());
        baseSteps.getTestContext().setRegisterClientRequest(request);
    }
    
    @Given("I have a registered client name {string} and email {string}")
    public void i_have_a_registered_client_name_and_email(String clientName, String email) {
        RegisterClientRequest request = new RegisterClientRequest();
        request.setClientName(clientName);
        request.setClientEmail(email);
        baseSteps.getTestContext().setRegisterClientRequest(request);
    }
    
    @When("I register the client")
    public void i_register_the_client() {
        RegisterClientRequest request = baseSteps.getTestContext().getRegisterClientRequest();
        baseSteps.registerClient(request);
    }

    @Then("the response should contain an accessToken")
    public void the_response_should_contain_an_access_token() {
        baseSteps.assertResponseContains(Constants.ACCESS_TOKEN);
    }

} 