package com.MumbaiIT.repositories;

import com.MumbaiIT.entities.JobPosting;
import com.MumbaiIT.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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

    // =====================================
// Search Jobs
// =====================================
    @Query("""
SELECT j FROM JobPosting j
WHERE LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
   OR LOWER(j.companyName) LIKE LOWER(CONCAT('%', :keyword, '%'))
   OR LOWER(j.location) LIKE LOWER(CONCAT('%', :keyword, '%'))
""")
    List<JobPosting> searchJobs(@Param("keyword") String keyword);


    // ==========================================
// Filter Jobs
// ==========================================
    @Query("""
SELECT j
FROM JobPosting j
WHERE
(:location IS NULL OR LOWER(j.location)=LOWER(:location))
AND
(:employmentType IS NULL OR j.employmentType=:employmentType)
AND
(:workArrangement IS NULL OR j.workArrangement=:workArrangement)
""")
    List<JobPosting> filterJobs(

            @Param("location") String location,

            @Param("employmentType") String employmentType,

            @Param("workArrangement") String workArrangement

    );

    List<JobPosting> findByPostedBy(User postedBy);
}
