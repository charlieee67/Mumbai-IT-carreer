package com.MumbaiIT.controller;

import com.MumbaiIT.dto.*;
import com.MumbaiIT.entities.Application;
import com.MumbaiIT.services.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping("/api/jobs/{jobId}/apply")
    public ApplicationResponse applyJob(
            @PathVariable Long jobId,
            Authentication authentication) {

        return applicationService.applyJob(
                  jobId,
                  authentication.getName()
        );
    }
    @GetMapping("/api/applications/my")
    public List<ApplicationSummaryResponse>
    getMyApplications(
            Authentication authentication) {

        return applicationService
                .getMyApplications(
                        authentication.getName());
    }
    @GetMapping("/api/jobs/{jobId}/applications")
    public List<ApplicantResponse>
    getApplicantsForJob(
            @PathVariable Long jobId) {

        return applicationService
                .getApplicantsForJob(jobId);
    }
    @PutMapping("/api/applications/{applicationId}/status")
    public ApplicationStatusResponse
    updateStatus(

            @PathVariable Long applicationId,

            @RequestBody
            UpdateApplicationStatusRequest request) {

        return applicationService
                .updateStatus(
                        applicationId,
                        request.getStatus()
                );
    }
}