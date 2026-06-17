package com.sgp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;

import com.sgp.entity.JobApplication;
import com.sgp.service.JobApplicationService;
import com.sgp.repository.JobApplicationRepository;
import com.sgp.repository.UserRepository;

import java.nio.file.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class JobApplicationController {

    @Autowired
    private JobApplicationService applicationService;

    @Autowired
    private JobApplicationRepository applicationRepository;

    @Autowired
    private UserRepository userRepository;

    // =========================
    // USER: Apply for Job (FILE UPLOAD)
    // =========================
    @PostMapping(value = "/jobs/{jobId}/apply", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> applyForJob(
            @PathVariable("jobId") Long jobId,
            @RequestParam("file") MultipartFile file,
            @AuthenticationPrincipal User loggedInUser) {

        try {
            // ✅ Validate file
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("File is empty");
            }

            // ✅ Get logged-in user
            com.sgp.entity.User userEntity = userRepository
                    .findByEmail(loggedInUser.getUsername())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // ✅ Create uploads folder (inside project root)
            Path uploadPath = Paths.get("uploads");
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // ✅ Generate unique filename
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            // ✅ Save file
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // ✅ Save application
            JobApplication application = new JobApplication();
            application.setApplicantName(userEntity.getFullName());
            application.setEmail(userEntity.getEmail());
            application.setResumeFileName(fileName);

            JobApplication saved = applicationService.applyForJob(jobId, application);

            return ResponseEntity.ok(saved);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error uploading file: " + e.getMessage());
        }
    }

    // =========================
    // ADMIN: Get all applications
    // =========================
    @GetMapping("/admin/job-applications")
    public ResponseEntity<List<JobApplication>> getAllApplications() {
        return ResponseEntity.ok(applicationRepository.findAll());
    }

    // =========================
    // ADMIN: View Resume
    // =========================
    @GetMapping("/admin/resume/{fileName}")
    public ResponseEntity<Resource> viewResume(@PathVariable("fileName") String fileName) {

        try {
            Path path = Paths.get("uploads").resolve(fileName);
            Resource resource = new UrlResource(path.toUri());

            if (!resource.exists()) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(resource);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}