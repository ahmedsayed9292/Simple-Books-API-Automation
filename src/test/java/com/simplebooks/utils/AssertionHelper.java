package com.simplebooks.utils;

import org.testng.Assert;
import io.restassured.response.Response;

public class AssertionHelper {
    
    public static void assertStatusCode(Response response, int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        Assert.assertEquals(actualStatusCode, expectedStatusCode, 
            "Expected status code " + expectedStatusCode + " but got " + actualStatusCode);
    }
    
    public static void assertResponseContains(Response response, String expectedContent) {
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains(expectedContent), 
            "Response should contain '" + expectedContent + "' but it doesn't");
    }
    
    public static void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }
} 