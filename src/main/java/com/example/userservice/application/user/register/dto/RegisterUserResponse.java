package com.example.userservice.application.user.register.dto;

import com.example.userservice.domain.user.User;
import lombok.Builder;
import lombok.Value;
import java.time.LocalDateTime;
import java.util.UUID;

@Value
@Builder
public class RegisterUserResponse {
    UUID id;
    String email;
    String firstName;
    String lastName;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
    
    // Factory method: Domain -> DTO
    public static RegisterUserResponse from(User user) {
        return RegisterUserResponse.builder()
            .id(user.getId().getValue())
            .email(user.getEmail().getValue())
            .firstName(user.getFirstName())
            .lastName(user.getLastName())
            .createdAt(user.getCreatedAt())
            .updatedAt(user.getUpdatedAt())
            .build();
    }
}

