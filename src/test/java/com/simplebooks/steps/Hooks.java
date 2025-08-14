package com.simplebooks.steps;

import com.simplebooks.utils.TestContext;
import com.simplebooks.utils.Constants;
import io.cucumber.java.Scenario;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.qameta.allure.Allure;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        TestContext testContext = TestContext.getInstance();
        testContext.clearContext();
        
        logStep("Starting scenario: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        logStep("Finished scenario: " + scenario.getName() + " with status: " + scenario.getStatus());
        
        TestContext testContext = TestContext.getInstance();
        if (testContext != null) {
            testContext.clearContext();
        }
    }
    
    private void logStep(String message) {
        System.out.println(Constants.STEP_PREFIX + message);
        Allure.step(message);
    }
}