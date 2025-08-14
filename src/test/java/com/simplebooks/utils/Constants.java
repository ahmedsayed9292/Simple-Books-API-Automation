package com.simplebooks.utils;

// Centralized constants to avoid magic strings
public class Constants {
    
    // Context field names
    public static final String ACCESS_TOKEN = "accessToken";
    public static final String ORDER_ID = "orderId";
    public static final String BOOK_ID = "bookId";

    // Response field names
    public static final String ID = "id";
    public static final String CUSTOMER_NAME = "customerName";
    public static final String QUANTITY = "quantity";
    public static final String TIMESTAMP = "timestamp";

    // Status codes
    public static final int STATUS_CREATED = 201;
    public static final int STATUS_NO_CONTENT = 204;

    // Logging prefixes
    public static final String STEP_PREFIX = "STEP: ";

} 