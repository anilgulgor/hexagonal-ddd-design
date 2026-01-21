package com.example.userservice.domain.user;

public class Email {
    private final String value;

    public Email(String value) {
        if (value == null || !value.contains("@")) {
            throw new IllegalArgumentException("Invalid Email");
        }

        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
}
