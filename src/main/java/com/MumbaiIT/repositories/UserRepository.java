package com.MumbaiIT.repositories;

import com.MumbaiIT.entities.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    @Query("""
       SELECT u
       FROM User u
       WHERE u.email = :email
       """)
    Optional<User> findByEmail(
            @Param("email") String email);
//    Optional<User> findByEmail(@Email(message = "Invalid email format") @NotBlank(message = "Email is required") String email);
}
