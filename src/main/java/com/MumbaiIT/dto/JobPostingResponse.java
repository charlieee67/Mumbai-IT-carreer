package com.MumbaiIT.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobPostingResponse {

    private Long id;

    // Job Details
    private String title;

    private String companyName;

    private String location;

    private String description;

    private String salaryRange;

    // Job Type
    private String employmentType;

    private String workArrangement;

    // Recruiter Details
    private String recruiterName;

    // Job Status
    private String status;

    // Audit Fields
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime publishedAt;

}