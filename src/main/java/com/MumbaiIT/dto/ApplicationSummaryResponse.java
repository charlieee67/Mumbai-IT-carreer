package com.MumbaiIT.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApplicationSummaryResponse {

    private Long applicationId;
    private String jobTitle;
    private String companyName;
    private String status;
}