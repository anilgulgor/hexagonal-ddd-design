package com.example.userservice.domain.user;

public class Password {
    private final String value;

    // Constructor: Raw password için (validasyon yapar)
    public Password(String value) {
        if (value == null || value.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 chars");
        }
        this.value = value;
    }
    
    // Private constructor: Factory method için (validasyon yapmaz)
    private Password(String value, boolean skipValidation) {
        if (value == null) {
            throw new IllegalArgumentException("Password cannot be null");
        }
        this.value = value;
    }
    
    // Factory method: Hash'lenmiş password için (validasyon yapmaz)
    public static Password of(String hashedPassword) {
        return new Password(hashedPassword, true);
    }
    
    public String getValue() {
        return value;
    }
}
