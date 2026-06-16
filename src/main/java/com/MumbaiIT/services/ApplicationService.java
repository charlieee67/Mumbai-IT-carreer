package com.MumbaiIT.services;
import com.MumbaiIT.dto.ApplicantResponse;
import com.MumbaiIT.dto.ApplicationResponse;
import com.MumbaiIT.dto.ApplicationStatusResponse;
import com.MumbaiIT.dto.ApplicationSummaryResponse;
import com.MumbaiIT.entities.Application;
import com.MumbaiIT.entities.JobPosting;
import com.MumbaiIT.entities.User;
import com.MumbaiIT.repositories.ApplicationRepository;
import com.MumbaiIT.repositories.JobPostingRepository;
import com.MumbaiIT.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobPostingRepository jobPostingRepository;
    private final UserRepository userRepository;

    public ApplicationResponse applyJob(
            Long jobId,
            String email) {

        User applicant = userRepository
                .findByEmail(email)
                .orElseThrow();

        JobPosting job = jobPostingRepository
                .findById(jobId)
                .orElseThrow();
        if (applicationRepository
                .existsByApplicantAndJob(
                        applicant,
                        job)) {

            throw new RuntimeException(
                    "You have already applied for this job");
        }

        Application application = new Application();

        application.setApplicant(applicant);
        application.setJob(job);

        Application saved =
                applicationRepository.save(application);


        return new ApplicationResponse(
                saved.getId(),
                saved.getJob().getId(),
                saved.getApplicant().getEmail(),
                saved.getStatus()
        );
    }

    public List<ApplicantResponse>
    getApplicantsForJob(Long jobId) {

        JobPosting job =
                jobPostingRepository
                        .findById(jobId)
                        .orElseThrow();

        List<Application> applications =
                applicationRepository
                        .findByJob(job);

        return applications.stream()
                .map(application ->
                        new ApplicantResponse(
                                application.getId(),
                                application.getApplicant()
                                        .getFullName(),
                                application.getApplicant()
                                        .getEmail(),
                                application.getStatus()
                        )
                )
                .toList();
    }

    public ApplicationStatusResponse
    updateStatus(
            Long applicationId,
            String status) {

        Application application =
                applicationRepository
                        .findById(applicationId)
                        .orElseThrow();

        application.setStatus(status);

        Application saved =
                applicationRepository
                        .save(application);

        return new ApplicationStatusResponse(
                saved.getId(),
                saved.getStatus()
        );
    }

    public List<ApplicationSummaryResponse>
    getMyApplications(String email) {

        User applicant = userRepository
                .findByEmail(email)
                .orElseThrow();

        List<Application> applications =
                applicationRepository
                        .findByApplicant(applicant);

        return applications.stream()
                .map(application ->
                        new ApplicationSummaryResponse(
                                application.getId(),
                                application.getJob().getTitle(),
                                application.getJob().getCompanyName(),
                                application.getStatus()
                        )
                )
                .toList();
    }
}