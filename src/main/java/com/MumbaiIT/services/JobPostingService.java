package com.MumbaiIT.services;

import com.MumbaiIT.dto.JobPostingRequest;
import com.MumbaiIT.entities.JobPosting;
import com.MumbaiIT.entities.User;
import com.MumbaiIT.repositories.JobPostingRepository;
import com.MumbaiIT.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostingService {

    private final JobPostingRepository jobRepository;
    private final UserRepository userRepository;

    public JobPosting createJob(
            JobPostingRequest request,
            String email) {

        User recruiter = userRepository
                .findByEmail(email)
                .orElseThrow();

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
    public List<JobPosting> getAllJobs() {
        return jobRepository.findAll();
    }
}