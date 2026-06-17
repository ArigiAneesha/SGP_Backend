package com.sgp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminDashboardResponse {

    private long totalUsers;
    private long totalContacts;
    private long totalJobs;
    private long totalApplications;

    private long pendingContacts;
    private long inProgressContacts;
    private long completedContacts;
    private long rejectedContacts;
}