package com.MumbaiIT.repositories;

import com.MumbaiIT.entities.Application;
import com.MumbaiIT.entities.JobPosting;
import com.MumbaiIT.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository
        extends JpaRepository<Application, Long> {
    boolean existsByApplicantAndJob(
            User applicant,
            JobPosting job);

    List<Application> findByJob(
            JobPosting job);

    @Query("""
       SELECT a
       FROM Application a
       JOIN FETCH a.applicant
       WHERE a.job.id = :jobId
       """)
    List<Application> findApplicationsWithApplicant(
            @Param("jobId") Long jobId);

    @Query("""
       SELECT a
       FROM Application a
       JOIN FETCH a.job
       WHERE a.applicant.id = :userId
       """)
    List<Application> findMyApplications(
            @Param("userId") Long userId);

    List<Application>
    findByApplicant(User applicant);
}
