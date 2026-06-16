package com.MumbaiIT.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApplicationStatusResponse {

    private Long applicationId;
    private String status;
}