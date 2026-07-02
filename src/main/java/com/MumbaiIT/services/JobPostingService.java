package com.MumbaiIT.services;

import com.MumbaiIT.dto.JobPostingRequest;
import com.MumbaiIT.dto.JobPostingResponse;
import com.MumbaiIT.entities.JobPosting;
import com.MumbaiIT.entities.User;
import com.MumbaiIT.repositories.JobPostingRepository;
import com.MumbaiIT.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostingService {

    private final JobPostingRepository jobRepository;
    private final UserRepository userRepository;

    // ==========================
    // Create Job
    // ==========================
    public JobPosting createJob(
            JobPostingRequest request,
            String email) {

        User recruiter = userRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Recruiter not found"));

        JobPosting job = new JobPosting();

        job.setTitle(request.getTitle());
        job.setCompanyName(request.getCompanyName());
        job.setLocation(request.getLocation());
        job.setDescription(request.getDescription());
        job.setSalaryRange(request.getSalaryRange());
        job.setEmploymentType(request.getEmploymentType());
        job.setWorkArrangement(request.getWorkArrangement());
        job.setPostedBy(recruiter);

        return jobRepository.save(job);
    }

    // ==========================
    // Get All Jobs
    // ==========================
    public List<JobPostingResponse> getAllJobs() {

        return jobRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =====================================
// Search Jobs
// =====================================
    public List<JobPostingResponse> searchJobs(String keyword) {

        return jobRepository.searchJobs(keyword)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ==========================
    // Get Job By Id
    // ==========================
    public JobPostingResponse getJobById(Long id) {

        JobPosting job = jobRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found"));

        return mapToResponse(job);
    }


    // ==========================
    // Recruiter's Jobs
    // ==========================
    public List<JobPostingResponse> getJobsCreatedByRecruiter() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User recruiter = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Recruiter not found"));

        return jobRepository.findByPostedBy(recruiter)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    // ==========================================
// Phase 2 - Update Job
// Paste below getJobById()
// ==========================================
    public JobPostingResponse updateJob(
            Long id,
            JobPostingRequest request) {

        JobPosting job = jobRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Job not found"));

        updateJobFields(job, request);

        JobPosting updatedJob = jobRepository.save(job);

        return mapToResponse(updatedJob);
    }
    // ==========================================
// Filter Jobs
// ==========================================
    public List<JobPostingResponse> filterJobs(

            String location,

            String employmentType,

            String workArrangement) {

        return jobRepository
                .filterJobs(
                        location,
                        employmentType,
                        workArrangement)

                .stream()

                .map(this::mapToResponse)

                .toList();
    }

    // ==========================
    // Entity -> DTO
    // ==========================
    private JobPostingResponse mapToResponse(JobPosting job) {

        JobPostingResponse response = new JobPostingResponse();

        response.setId(job.getId());
        response.setTitle(job.getTitle());
        response.setCompanyName(job.getCompanyName());
        response.setLocation(job.getLocation());
        response.setDescription(job.getDescription());
        response.setSalaryRange(job.getSalaryRange());
        response.setEmploymentType(job.getEmploymentType());
        response.setWorkArrangement(job.getWorkArrangement());
        response.setRecruiterName(job.getPostedBy().getFullName());
        response.setStatus(job.getStatus());
        response.setCreatedAt(job.getCreatedAt());
        response.setUpdatedAt(job.getUpdatedAt());
        response.setPublishedAt(job.getPublishedAt());

        return response;
    }

    // ==========================================
// Helper Method
// Paste below mapToResponse()
// ==========================================
    private void updateJobFields(
            JobPosting job,
            JobPostingRequest request) {

        job.setTitle(request.getTitle());

        job.setCompanyName(request.getCompanyName());

        job.setLocation(request.getLocation());

        job.setDescription(request.getDescription());

        job.setSalaryRange(request.getSalaryRange());

        job.setEmploymentType(request.getEmploymentType());

        job.setWorkArrangement(request.getWorkArrangement());
    }
}