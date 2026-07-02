package com.MumbaiIT.controller;

import com.MumbaiIT.dto.JobPostingRequest;
import com.MumbaiIT.dto.JobPostingResponse;
import com.MumbaiIT.entities.JobPosting;
import com.MumbaiIT.services.JobPostingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class JobPostingController {

    private final JobPostingService jobPostingService;

    // Create Job
    @PostMapping("/api/jobs")
    public ResponseEntity<JobPosting> createJob(
            @RequestBody JobPostingRequest request,
            Authentication authentication) {

        JobPosting job = jobPostingService.createJob(
                request,
                authentication.getName());

        return ResponseEntity.ok(job);
    }

    // Get All Jobs
    @GetMapping("/api/jobs")
    public ResponseEntity<List<JobPostingResponse>> getAllJobs() {

        return ResponseEntity.ok(
                jobPostingService.getAllJobs()
        );
    }
    // ==========================================
// Filter Jobs
// ==========================================
    @GetMapping("/api/jobs/filter")
    public ResponseEntity<List<JobPostingResponse>> filterJobs(

            @RequestParam(required = false)
            String location,

            @RequestParam(required = false)
            String employmentType,

            @RequestParam(required = false)
            String workArrangement) {

        return ResponseEntity.ok(

                jobPostingService.filterJobs(

                        location,

                        employmentType,

                        workArrangement)

        );
    }

    // Get Job By Id
    @GetMapping("/api/jobs/{id}")
    public ResponseEntity<JobPostingResponse> getJobById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                jobPostingService.getJobById(id)
        );
    }

    // ==========================================
// Phase 2 - Update Job
// Paste below getJobById()
// ==========================================
    @PutMapping("/api/jobs/{id}")
    public ResponseEntity<JobPostingResponse> updateJob(
            @PathVariable Long id,
            @RequestBody JobPostingRequest request) {

        return ResponseEntity.ok(
                jobPostingService.updateJob(id, request)
        );
    }
    // ==========================================

    // Recruiter's Jobs
    @GetMapping("/api/jobs/my")
    public ResponseEntity<List<JobPostingResponse>> getMyJobs() {

        return ResponseEntity.ok(
                jobPostingService.getJobsCreatedByRecruiter()
        );
    }

    @GetMapping("/api/jobs/search")
    public ResponseEntity<List<JobPostingResponse>> searchJobs(
            @RequestParam String keyword) {

        return ResponseEntity.ok(
                jobPostingService.searchJobs(keyword)
        );
    }

}