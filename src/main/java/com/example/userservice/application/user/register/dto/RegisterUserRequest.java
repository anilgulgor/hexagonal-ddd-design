package com.example.userservice.application.user.register.dto;

import lombok.Value;

@Value
public class RegisterUserRequest {
    String email;
    String password;
    String firstName;
    String lastName;
}

