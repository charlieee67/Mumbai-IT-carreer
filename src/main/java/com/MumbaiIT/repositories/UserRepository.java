package com.MumbaiIT.repositories;

import com.MumbaiIT.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
