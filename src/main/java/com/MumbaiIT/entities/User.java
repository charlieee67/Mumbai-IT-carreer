package com.MumbaiIT.entities;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Authentication Fields
    @Column(unique = true, length = 255)
//    @Email(message = "Email must be valid")
//    @NotBlank(message = "Email is required")
    private String email;

    @Column( length = 255)
    @JsonIgnore
//    @NotBlank(message = "Password is required")
//    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    // Profile Fields
    @Column(name = "full_name", length = 255)
//    @NotBlank(message = "Full name is required")
    private String fullName;

    @Column(length = 15)
//    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    private String phone;

    // Role & Status
    @Enumerated(EnumType.STRING)
    @Column( length = 20)
    private Role role;

    @Column(name = "is_active")
    private Boolean isActive = true;

    // Audit Fields
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
