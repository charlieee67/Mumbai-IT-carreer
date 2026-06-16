package com.MumbaiIT.controller;

import com.MumbaiIT.dto.JobPostingRequest;
import com.MumbaiIT.entities.JobPosting;
import com.MumbaiIT.services.JobPostingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class JobPostingController {

    private final JobPostingService jobPostingService;

    @PostMapping("/api/jobs")
    public JobPosting createJob(@RequestBody JobPostingRequest jobPostingRequest,
                                Authentication authentication) {
                return jobPostingService.createJob(jobPostingRequest,authentication.getName());
    }

//    @GetMapping("/api/jobs")
//    public List<JobPosting> getAllJobs() {
//        return jobPostingService.getAllJobs();
//    }
    @GetMapping("/api/jobs")
    public List<JobPosting> getAllJobs() {

        System.out.println("GET /api/jobs reached controller");

        return jobPostingService.getAllJobs();
    }
}