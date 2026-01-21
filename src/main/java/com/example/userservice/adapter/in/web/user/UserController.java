package com.example.userservice.adapter.in.web.user;

import com.example.userservice.application.user.register.RegisterUserService;
import com.example.userservice.application.user.register.dto.RegisterUserRequest;
import com.example.userservice.application.user.register.dto.RegisterUserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    
    private final RegisterUserService registerUserService;
    
    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> register(
            @RequestBody RegisterUserRequest request // ← DTO alıyor
    ) {
        // Use Case'e DTO gönder, DTO al
        RegisterUserResponse response = registerUserService.execute(request);
        
        // ResponseEntity ile sar ve HTTP status code ekle
        return ResponseEntity
                .status(HttpStatus.CREATED) // 201 Created
                .body(response); // DTO'yu body'de döndür
    }
}
