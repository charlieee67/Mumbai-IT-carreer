package com.MumbaiIT.repositories;

import com.MumbaiIT.entities.JobPosting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface JobPostingRepository
        extends JpaRepository<JobPosting, Long> {
    @Query("""
        SELECT j
        FROM JobPosting j
        JOIN FETCH j.postedBy
        """
    )
    public List<JobPosting> findAll();
}
