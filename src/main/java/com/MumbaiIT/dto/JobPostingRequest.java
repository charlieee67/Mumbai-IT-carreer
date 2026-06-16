package com.MumbaiIT.dto;

import lombok.Data;

@Data
public class JobPostingRequest {

    private String title;
    private String companyName;
    private String location;
    private String description;
    private String salaryRange;
    private String employmentType;
    private String workArrangement;

}