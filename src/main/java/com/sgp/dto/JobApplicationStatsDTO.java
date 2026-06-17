package com.sgp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JobApplicationStatsDTO {
    private String jobTitle;
    private long applications;
}