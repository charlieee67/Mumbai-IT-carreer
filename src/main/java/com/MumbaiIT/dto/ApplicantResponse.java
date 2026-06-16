package com.MumbaiIT.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApplicantResponse {

    private Long applicationId;
    private String applicantName;
    private String applicantEmail;
    private String status;
}