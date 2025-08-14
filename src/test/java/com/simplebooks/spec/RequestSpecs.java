package com.simplebooks.spec;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.LogConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class RequestSpecs {
    
    private static final Properties properties = new Properties();
    private static final String PROPERTIES_FILE = "config.properties";
    private static final String DEFAULT_BASE_URL = "https://simple-books-api.click";
    
    static {
        loadProperties();
    }
    
    // Load properties from config file
    private static void loadProperties() {
        try (InputStream input = RequestSpecs.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
            if (input == null) {
                System.err.println("Unable to find " + PROPERTIES_FILE + ", using default base URL");
                return;
            }
            properties.load(input);
        } catch (IOException e) {
            System.err.println("Error loading properties file: " + e.getMessage());
        }
    }
    
    public static String getBaseUrl() {
        return properties.getProperty("base.url", DEFAULT_BASE_URL);
    }

    // Default request specification
    public static RequestSpecification getDefaultRequestSpec() {
        return new RequestSpecBuilder()
            .setBaseUri(getBaseUrl())
            .setContentType(ContentType.JSON)
            .setAccept(ContentType.JSON)
            .setConfig(RestAssuredConfig.config()
                .logConfig(LogConfig.logConfig()
                    .enableLoggingOfRequestAndResponseIfValidationFails())
                .redirect(io.restassured.config.RedirectConfig.redirectConfig()
                    .followRedirects(true)
                    .maxRedirects(5)))
            .log(LogDetail.ALL)
            .build();
    }

    // Authenticated request specification with Bearer token
    public static RequestSpecification getAuthenticatedRequestSpec(String accessToken) {
        return new RequestSpecBuilder()
            .setBaseUri(getBaseUrl())
            .setContentType(ContentType.JSON)
            .setAccept(ContentType.JSON)
            .addHeader("Authorization", "Bearer " + accessToken)
            .setConfig(RestAssuredConfig.config()
                .logConfig(LogConfig.logConfig()
                    .enableLoggingOfRequestAndResponseIfValidationFails())
                .redirect(io.restassured.config.RedirectConfig.redirectConfig()
                    .followRedirects(true)
                    .maxRedirects(5)))
            .log(LogDetail.ALL)
            .build();
    }
} 