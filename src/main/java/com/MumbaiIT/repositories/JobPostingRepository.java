package com.MumbaiIT.repositories;

import com.MumbaiIT.entities.JobPosting;
import org.springframework.data.jpa.repository.JpaRepository;


public interface JobPostingRepository
        extends JpaRepository<JobPosting, Long> {
}
