package com.MumbaiIT.entities;

// JobPosting.java

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "job_postings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobPosting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Job Details
    @Column(nullable = false, length = 255)
//    @NotBlank(message = "Job title is required")
    private String title;

    @Column(name = "company_name", nullable = false, length = 255)
//    @NotBlank(message = "Company name is required")
    private String companyName;

    @Column(length = 100)
    private String location;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "salary_range", length = 100)
    private String salaryRange;

    // Job Type
    @Column(name = "employment_type", length = 20)
    private String employmentType = "FULL_TIME";

    @Column(name = "work_arrangement", length = 20)
    private String workArrangement = "ONSITE";

    // Relationship
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "posted_by", nullable = false)
//    @NotNull(message = "Job must have a poster")
    private User postedBy;

    // Status
    @Column(nullable = false, length = 20)
    private String status = "PUBLISHED";

    // Audit Fields
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    // Helper Methods
    public boolean isPublished() {
        return "PUBLISHED".equals(this.status);
    }

    public boolean isClosed() {

        return "CLOSED".equals(this.status);
    }

    public void publish() {
        this.status = "PUBLISHED";
        this.publishedAt = LocalDateTime.now();
    }

    public void close() {
        this.status = "CLOSED";
    }
}
