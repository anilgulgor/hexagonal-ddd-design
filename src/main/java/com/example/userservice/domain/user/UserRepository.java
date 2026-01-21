package com.example.userservice.domain.user;

import java.util.Optional;

public interface UserRepository {
    // Port, domain ihtiyacı. Implementasyonu yok.
    User save(User user);
    Optional<User> findByEmail(Email email);
    Optional<User> findById(UserId id);
    boolean existsByEmail(Email email);
}
