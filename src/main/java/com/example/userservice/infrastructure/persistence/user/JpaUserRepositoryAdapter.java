package com.example.userservice.infrastructure.persistence.user;

import com.example.userservice.domain.user.Email;
import com.example.userservice.domain.user.Password;
import com.example.userservice.domain.user.User;
import com.example.userservice.domain.user.UserId;
import com.example.userservice.domain.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JpaUserRepositoryAdapter implements UserRepository {

    private final JpaUserRepository jpaUserRepository;

    @Override
    public User save(User user) {
        // Domain -> Entity mapping
        UserEntity userEntity = new UserEntity();

        if (user.getId() != null) {

            if (jpaUserRepository.findById(user.getId().getValue()).isPresent()) {
                userEntity.setId(user.getId().getValue());
            }

        }

        userEntity.setEmail(user.getEmail().getValue());
        userEntity.setPassword(user.getPassword().getValue());
        userEntity.setFirstName(user.getFirstName());
        userEntity.setLastName(user.getLastName());

        if (user.getCreatedAt() != null) {
            userEntity.setCreatedAt(user.getCreatedAt());
        } else {
            userEntity.setCreatedAt(LocalDateTime.now());
        }
        
        userEntity.setUpdatedAt(LocalDateTime.now());

        UserEntity savedUserEntity = jpaUserRepository.save(userEntity);
        
        // Entity -> Domain mapping
        User savedUser = User.builder()
            .id(UserId.of(savedUserEntity.getId()))
            .email(new Email(savedUserEntity.getEmail()))
            .password(Password.of(savedUserEntity.getPassword()))
            .firstName(savedUserEntity.getFirstName())
            .lastName(savedUserEntity.getLastName())
            .createdAt(savedUserEntity.getCreatedAt())
            .updatedAt(savedUserEntity.getUpdatedAt())
            .build();
        
        return savedUser;
    }

    @Override
    public Optional<User> findByEmail(Email email) {
        UserEntity userEntity = jpaUserRepository.findByEmail(email.getValue())
        .orElse(null);

        return getUser(userEntity);
    }

    @Override
    public Optional<User> findById(UserId id) {
        UserEntity userEntity = jpaUserRepository.findById(id.getValue())
        .orElse(null);

        return getUser(userEntity);
    }

    @Override
    public boolean existsByEmail(Email email) {
        return jpaUserRepository.existsByEmail(email.getValue());
    }

    private Optional<User> getUser(UserEntity userEntity) {
        if (userEntity == null) {
            return Optional.empty();
        }

        return Optional.of(User.builder()
                .id(UserId.of(userEntity.getId()))
                .email(new Email(userEntity.getEmail()))
                .password(Password.of(userEntity.getPassword())) // Hash'lenmiş password için Password.of() kullan
                .firstName(userEntity.getFirstName())
                .lastName(userEntity.getLastName())
                .createdAt(userEntity.getCreatedAt())
                .updatedAt(userEntity.getUpdatedAt())
                .build());
    }
}
