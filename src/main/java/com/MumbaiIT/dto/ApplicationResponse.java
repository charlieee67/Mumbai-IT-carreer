package com.MumbaiIT.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApplicationResponse {

    private Long applicationId;
    private Long jobId;
    private String applicantEmail;
    private String status;
}