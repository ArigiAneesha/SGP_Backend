package com.sgp.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.sgp.dto.DashboardSummaryDTO;
import com.sgp.enums.ServiceStatus;
import com.sgp.repository.ContactRepository;
import com.sgp.repository.JobApplicationRepository;
import com.sgp.repository.JobRepository;
import com.sgp.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class AdminAnalyticsService {

    private final UserRepository userRepository;
    private final ContactRepository contactRepository;
    private final JobRepository jobRepository;
    private final JobApplicationRepository jobApplicationRepository;

    public DashboardSummaryDTO getDashboardSummary() {

        return DashboardSummaryDTO.builder()
                .totalUsers(userRepository.count())
                .totalContacts(contactRepository.count())
                .totalJobs(jobRepository.count())
                .totalApplications(jobApplicationRepository.count())

                .pendingContacts(contactRepository.countByStatus(ServiceStatus.PENDING))
                .inProgressContacts(contactRepository.countByStatus(ServiceStatus.IN_PROGRESS))
                .completedContacts(contactRepository.countByStatus(ServiceStatus.COMPLETED))
                .rejectedContacts(contactRepository.countByStatus(ServiceStatus.REJECTED))

                .build();
    }
}