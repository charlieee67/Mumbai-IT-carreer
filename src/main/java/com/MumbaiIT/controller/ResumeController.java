package com.MumbaiIT.controller;

import com.MumbaiIT.services.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping("/upload")
    public Map<String, String> uploadResume(
            @RequestParam("file")
            MultipartFile file,
            Authentication authentication)
            throws IOException {

        String filePath =
                resumeService
                        .uploadAndSaveResume(
                                file,
                                authentication.getName()
                        );

        return Map.of(
                "resumeUrl",
                filePath
        );
    }
}