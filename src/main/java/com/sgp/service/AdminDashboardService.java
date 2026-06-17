package com.sgp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sgp.dto.AdminDashboardResponse;
import com.sgp.enums.ServiceStatus;
import com.sgp.repository.ContactRepository;
import com.sgp.repository.JobApplicationRepository;
import com.sgp.repository.JobRepository;
import com.sgp.repository.UserRepository;

@Service
public class AdminDashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    public AdminDashboardResponse getDashboardStats() {

        long totalUsers = userRepository.count();
        long totalContacts = contactRepository.count();
        long totalJobs = jobRepository.count();
        long totalApplications = jobApplicationRepository.count();

        long pending = contactRepository.countByStatus(ServiceStatus.PENDING);
        long inProgress = contactRepository.countByStatus(ServiceStatus.IN_PROGRESS);
        long completed = contactRepository.countByStatus(ServiceStatus.COMPLETED);
        long rejected = contactRepository.countByStatus(ServiceStatus.REJECTED);

        return new AdminDashboardResponse(
                totalUsers,
                totalContacts,
                totalJobs,
                totalApplications,
                pending,
                inProgress,
                completed,
                rejected
        );
    }
}