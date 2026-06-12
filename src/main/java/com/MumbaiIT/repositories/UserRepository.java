package com.MumbaiIT.repositories;

import com.MumbaiIT.entities.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<Object> findByEmail(@Email(message = "Invalid email format") @NotBlank(message = "Email is required") String email);
}
