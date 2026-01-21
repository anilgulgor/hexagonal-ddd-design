package com.example.userservice.application.user.register;

import com.example.userservice.application.user.register.dto.RegisterUserRequest;
import com.example.userservice.application.user.register.dto.RegisterUserResponse;
import com.example.userservice.domain.user.Email;
import com.example.userservice.domain.user.Password;
import com.example.userservice.domain.user.User;
import com.example.userservice.domain.user.UserId;
import com.example.userservice.domain.user.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class RegisterUserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserResponse execute(RegisterUserRequest request) {
        Email email = new Email(request.getEmail());
        Password password = new Password(request.getPassword());

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("User already exists");
        }

        // Yeni kayıt için ID oluştur (Domain immutable olduğu için gerekli)
        // Ama JpaUserRepositoryAdapter yeni kayıt için bu ID'yi görmezden gelir,
        // JPA otomatik olarak yeni ID oluşturur
        User user = User.builder()
            .id(UserId.of(UUID.randomUUID())) // Domain için gerekli, ama JPA yeni ID oluşturur
            .email(email)
            .password(Password.of(passwordEncoder.encode(password.getValue())))
            .firstName(request.getFirstName())
            .lastName(request.getLastName())
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();

        return RegisterUserResponse.from(userRepository.save(user));
    }
}
