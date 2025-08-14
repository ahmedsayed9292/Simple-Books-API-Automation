package com.simplebooks.utils;

import com.simplebooks.pojo.GetBookResponse;
import io.restassured.response.Response;
import com.simplebooks.pojo.RegisterClientRequest;
import java.util.HashMap;
import java.util.Map;

// Thread-safe context for sharing test data between steps
public class TestContext {
    private static final ThreadLocal<TestContext> context = new ThreadLocal<>();
    
    private final Map<String, Object> data = new HashMap<>();
    private Response response;
    
    public static TestContext getInstance() {
        if (context.get() == null) {
            context.set(new TestContext());
        }
        return context.get();
    }

    // Reset context for new scenario
    public void clearContext() {
        data.clear();
        response = null;
    }
    
    // Generic getter/setter for flexible data storage
    public void set(String key, Object value) {
        data.put(key, value);
    }
    
    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) data.get(key);
    }
    
    // Convenience methods for commonly used values
    public String getAccessToken() {
        return get(Constants.ACCESS_TOKEN);
    }
    
    public void setAccessToken(String accessToken) {
        set(Constants.ACCESS_TOKEN, accessToken);
    }
    
    public String getOrderId() {
        return get(Constants.ORDER_ID);
    }
    
    public void setOrderId(String orderId) {
        set(Constants.ORDER_ID, orderId);
    }
    
    public Integer getBookId() {
        return get(Constants.BOOK_ID);
    }
    
    public void setBookId(Integer bookId) {
        set(Constants.BOOK_ID, bookId);
    }

    public GetBookResponse getBookResponse() {
        return get("bookResponse");
    }

    public void setBookResponse(GetBookResponse bookResponse) {
        set("bookResponse", bookResponse);
    }

    public GetBookResponse[] getBookListResponse() {
        return getResponse().as(GetBookResponse[].class);
    }

    public RegisterClientRequest getRegisterClientRequest() {
        return get("registerClientRequest");
    }
    
    public void setRegisterClientRequest(RegisterClientRequest request) {
        set("registerClientRequest", request);
    }
    
    public Response getResponse() {
        return response;
    }
    
    public void setResponse(Response response) {
        this.response = response;
    }
} 