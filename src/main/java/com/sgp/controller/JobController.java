package com.sgp.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sgp.entity.Job;
import com.sgp.repository.JobRepository;

@RestController
@RequestMapping("/api")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    // ADMIN: Create Job
    @PostMapping("/admin/jobs")
    public Job createJob(@RequestBody Job job) {
        job.setPostedAt(LocalDateTime.now());
        return jobRepository.save(job);
    }

    // ADMIN: Update Job
    @PutMapping("/admin/jobs/{id}")
    public Job updateJob(@PathVariable("id") Long id, @RequestBody Job jobDetails) {

        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        job.setTitle(jobDetails.getTitle());
        job.setDescription(jobDetails.getDescription());
        job.setLocation(jobDetails.getLocation());

        return jobRepository.save(job);
    }

    // ADMIN: Delete Job
    @DeleteMapping("/admin/jobs/{id}")
    public String deleteJob(@PathVariable("id") Long id) {
        jobRepository.deleteById(id);
        return "Job deleted successfully";
    }

    // USER: List Jobs
    @GetMapping("/jobs")
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
}