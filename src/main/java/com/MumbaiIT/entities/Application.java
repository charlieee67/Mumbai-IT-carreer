package com.MumbaiIT.entities;// Application.java

import jakarta.persistence.*;
//import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "application")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false)
    private JobPosting job;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "applicant_id", nullable = false)
//  @NotNull(message = "Application must have an applicant")
    private User applicant;

    // Status
    @Column( length = 20)
    private String status = "SUBMITTED";

    // Additional Data
    @Column(name = "cover_letter", columnDefinition = "TEXT")
    private String coverLetter;

    @Column(name = "resume_url", length = 500)
    private String resumeUrl;

    // Audit Fields
    @CreationTimestamp
    @Column(name = "applied_at", updatable = false)
    private LocalDateTime appliedAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "viewed_at")
    private LocalDateTime viewedAt;

    // Helper Methods
    public boolean isPending() {
        return "SUBMITTED".equals(this.status)
                || "VIEWED".equals(this.status);
    }

    public boolean isShortlisted() {
        return "SHORTLISTED".equals(this.status);
    }

    public boolean isClosed() {
        return "REJECTED".equals(this.status)
                || "WITHDRAWN".equals(this.status);
    }

    public void shortlist() {
        this.status = "SHORTLISTED";
    }

    public void reject() {
        this.status = "REJECTED";
    }

    public void withdraw() {
        this.status = "WITHDRAWN";
    }

    public void markAsViewed() {
        if ("SUBMITTED".equals(this.status)) {
            this.status = "VIEWED";
        }
        this.viewedAt = LocalDateTime.now();
    }
}