package com.MumbaiIT.services;

import com.MumbaiIT.entities.JobSeekerProfile;
import com.MumbaiIT.entities.User;
import com.MumbaiIT.repositories.JobSeekerProfileRepository;
import com.MumbaiIT.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@Service
@RequiredArgsConstructor
public class ResumeService {
    private final UserRepository userRepository;
    private final JobSeekerProfileRepository profileRepository;

    private final String UPLOAD_DIR = "uploads/";

    public String uploadResume(
            MultipartFile file)
            throws IOException {

        String fileName =
                System.currentTimeMillis()
                        + "_"
                        + file.getOriginalFilename();

        Path path =
                Paths.get(
                        UPLOAD_DIR,
                        fileName
                );

        Files.copy(
                file.getInputStream(),
                path,
                StandardCopyOption.REPLACE_EXISTING
        );

        return path.toString();
    }
    public String uploadAndSaveResume(
            MultipartFile file,
            String email)
            throws IOException {

        String filePath =
                uploadResume(file);

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        JobSeekerProfile profile =
                profileRepository
                        .findByUser(user)
                        .orElseThrow();

        profile.setResumeUrl(filePath);

        profileRepository.save(profile);

        return filePath;
    }
}