package com.sgp.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sgp.entity.Job;
import com.sgp.entity.JobApplication;
import com.sgp.repository.JobApplicationRepository;
import com.sgp.repository.JobRepository;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository applicationRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private NotificationService notificationService;

    public JobApplication applyForJob(Long jobId, JobApplication application) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        application.setJob(job);
        application.setAppliedAt(LocalDateTime.now());

        JobApplication savedApplication = applicationRepository.save(application);

        // ✅ ADMIN NOTIFICATION
        notificationService.notifyAdminJobApplication(
                application.getApplicantName(),
                job.getTitle()
        );

        return savedApplication;
    }
}