package com.sgp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final EmailService emailService;

    @Value("${sgp.admin.email}")
    private String adminEmail;

    public NotificationService(EmailService emailService) {
        this.emailService = emailService;
    }

    public void notifyAdminNewUser(String fullName, String email) {

        String subject = "New User Registration";

        String body = """
                A new user has registered.

                Name: %s
                Email: %s
                """.formatted(fullName, email);

        emailService.sendEmail(adminEmail, subject, body);
    }

    public void notifyAdminLogin(String email) {

        String subject = "User Login Alert";

        String body = """
                A user has logged in.

                Email: %s
                """.formatted(email);

        emailService.sendEmail(adminEmail, subject, body);
    }

 // 3️⃣ Service Request (FULL DETAILS)
    public void notifyAdminServiceRequest(
            String serviceType,
            String companyName,
            String officialEmail,
            String phoneNumber,
            String officeAddress,
            String workingHours,
            String messageText) {

        String subject = "New Service Contact Request - " + companyName;

        String body =
                "New Service Contact Request Received\n\n" +
                "Service Type: " + serviceType + "\n" +
                "Company Name: " + companyName + "\n" +
                "Official Email: " + officialEmail + "\n" +
                "Phone Number: " + phoneNumber + "\n" +
                "Office Address: " + officeAddress + "\n" +
                "Working Hours: " + workingHours + "\n\n" +
                "Message:\n" + messageText + "\n\n" +
                "Please login to admin dashboard to review.";

        emailService.sendEmail(adminEmail, subject, body);
    }

    public void notifyAdminJobApplication(String applicantName, String jobTitle) {

        String subject = "New Job Application";

        String body = """
                A new job application has been submitted.

                Applicant: %s
                Job: %s
                """.formatted(applicantName, jobTitle);

        emailService.sendEmail(adminEmail, subject, body);
    }
}