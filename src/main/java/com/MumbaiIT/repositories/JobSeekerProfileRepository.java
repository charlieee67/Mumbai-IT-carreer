package com.MumbaiIT.repositories;

import com.MumbaiIT.entities.JobSeekerProfile;
import com.MumbaiIT.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobSeekerProfileRepository
        extends JpaRepository<JobSeekerProfile, Long> {

    Optional<JobSeekerProfile> findByUser(User user);
}
