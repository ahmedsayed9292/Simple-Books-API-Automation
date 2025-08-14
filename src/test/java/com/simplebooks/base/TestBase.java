package com.simplebooks.base;

import com.simplebooks.utils.TestContext;
import com.simplebooks.utils.Constants;
import com.simplebooks.spec.RequestSpecs;
import com.simplebooks.spec.ResponseSpecs;
import io.qameta.allure.Allure;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.LogConfig;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

// Base class providing HTTP methods and API utilities
public abstract class TestBase {
    protected TestContext testContext = TestContext.getInstance();

    static {
            RestAssuredConfig.config()
            .logConfig(LogConfig.logConfig()
                    .enableLoggingOfRequestAndResponseIfValidationFails())
            .redirect(io.restassured.config.RedirectConfig.redirectConfig()
                    .followRedirects(true)
                    .maxRedirects(5));
    }

    // API-specific methods
    protected Response getBooks(String type, int limit) {
        return given()
            .spec(RequestSpecs.getDefaultRequestSpec())
            .queryParam("type", type)
            .queryParam("limit", limit)
            .when()
            .get("/books")
            .then()
            .spec(ResponseSpecs.getDefaultResponseSpec())
            .extract()
            .response();
    }

    protected Response getBookDetails(int bookId) {
        return given()
            .spec(RequestSpecs.getDefaultRequestSpec())
            .when()
            .get("/books/" + bookId)
            .then()
            .spec(ResponseSpecs.getDefaultResponseSpec())
            .extract()
            .response();
    }

    protected Response getApiStatus() {
        return given()
            .spec(RequestSpecs.getDefaultRequestSpec())
            .when()
            .get("/status")
            .then()
            .spec(ResponseSpecs.getDefaultResponseSpec())
            .extract()
            .response();
    }

    protected Response registerClient(Object request) {
        return given()
            .spec(RequestSpecs.getDefaultRequestSpec())
            .body(request)
            .when()
            .post("/api-clients")
            .then()
            .spec(ResponseSpecs.getDefaultResponseSpec())
            .extract()
            .response();
    }

    protected Response submitOrder(Object request, String accessToken) {
        return given()
            .spec(RequestSpecs.getAuthenticatedRequestSpec(accessToken))
            .body(request)
            .when()
            .post("/orders")
            .then()
            .spec(ResponseSpecs.getDefaultResponseSpec())
            .extract()
            .response();
    }
    
    protected Response submitOrderWithoutAuth(Object request) {
        return given()
            .spec(RequestSpecs.getDefaultRequestSpec())
            .body(request)
            .when()
            .post("/orders")
            .then()
            .spec(ResponseSpecs.getDefaultResponseSpec())
            .extract()
            .response();
    }

    protected Response updateOrder(String orderId, Object request, String accessToken) {
        return given()
            .spec(RequestSpecs.getAuthenticatedRequestSpec(accessToken))
            .body(request)
            .when()
            .patch("/orders/" + orderId)
            .then()
            .spec(ResponseSpecs.getDefaultResponseSpec())
            .extract()
            .response();
    }

    protected Response getOrderDetails(String orderId, String accessToken) {
        return given()
            .spec(RequestSpecs.getAuthenticatedRequestSpec(accessToken))
            .when()
            .get("/orders/" + orderId)
            .then()
            .spec(ResponseSpecs.getDefaultResponseSpec())
            .extract()
            .response();
    }

    protected Response deleteOrder(String orderId, String accessToken) {
        return given()
            .spec(RequestSpecs.getAuthenticatedRequestSpec(accessToken))
            .when()
            .delete("/orders/" + orderId)
            .then()
            .spec(ResponseSpecs.getDefaultResponseSpec())
            .extract()
            .response();
    }

    // Utility methods
    protected void logStep(String message) {
        System.out.println(Constants.STEP_PREFIX + message);
        Allure.step(message);
    }

    protected String getAccessToken(Response response) {
        return response.jsonPath().getString(Constants.ACCESS_TOKEN);
    }

    protected String getOrderID(Response response) {
        return response.jsonPath().getString(Constants.ORDER_ID);
    }
} 