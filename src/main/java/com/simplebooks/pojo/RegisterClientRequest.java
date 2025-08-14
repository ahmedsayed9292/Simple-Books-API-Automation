package com.simplebooks.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RegisterClientRequest {
    @JsonProperty("clientName")
    private String clientName;
    @JsonProperty("clientEmail")
    private String clientEmail;

    public RegisterClientRequest() {}
    
    public RegisterClientRequest(String clientName, String clientEmail) {
        this.clientName = clientName;
        this.clientEmail = clientEmail;
    }
    
    public String getClientName() { 
        return clientName; 
    }
    
    public void setClientName(String clientName) { 
        this.clientName = clientName; 
    }
    
    public String getClientEmail() { 
        return clientEmail; 
    }
    
    public void setClientEmail(String clientEmail) { 
        this.clientEmail = clientEmail; 
    }

} 