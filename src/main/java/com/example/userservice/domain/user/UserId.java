package com.example.userservice.domain.user;

import lombok.Value;

import java.util.UUID;

@Value
public class UserId {
    UUID value;

    public static UserId of(UUID value) {
        return new UserId(value);
    }
}
