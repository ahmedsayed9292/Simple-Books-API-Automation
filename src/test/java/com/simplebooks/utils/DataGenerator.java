package com.simplebooks.utils;

import com.github.javafaker.Faker;

public class DataGenerator {
    private static final Faker faker = new Faker();
    
    public static String generateUniqueEmail() {
        return faker.internet().emailAddress();
    }
    
    public static String generateFirstName() {
        return faker.name().firstName();
    }
} 