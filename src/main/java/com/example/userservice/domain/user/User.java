package com.example.userservice.domain.user;

import lombok.Builder;
import lombok.Value;
import lombok.With;

import java.time.LocalDateTime;

@Value
@Builder
@With
public class User {
    UserId id;
    Email email;
    Password password;
    String firstName;
    String lastName;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;

    // Domain Logic
    public User changeEmail(Email newEmail){
        if (newEmail == null) {
            throw new IllegalArgumentException("Email can not be null");
        }

        return this.withEmail(newEmail).withUpdatedAt(LocalDateTime.now());
    }
}