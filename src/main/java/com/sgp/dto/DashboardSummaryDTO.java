package com.sgp.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardSummaryDTO {

    private long totalUsers;
    private long totalContacts;
    private long totalJobs;
    private long totalApplications;

    private long pendingContacts;
    private long inProgressContacts;
    private long completedContacts;
    private long rejectedContacts;
}