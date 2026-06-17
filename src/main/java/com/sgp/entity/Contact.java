package com.sgp.entity;

import java.time.LocalDateTime;

import com.sgp.enums.Priority;
import com.sgp.enums.ServiceStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "contacts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Service type is required")
    @Column(nullable = false)
    private String serviceType;

    @NotBlank(message = "Company name is required")
    @Column(nullable = false)
    private String companyName;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Official email is required")
    @Column(nullable = false)
    private String officialEmail;

    @NotBlank(message = "Phone number is required")
    @Size(min = 10, message = "Phone number must be at least 10 digits")
    @Column(nullable = false)
    private String phoneNumber;

    @NotBlank(message = "Office address is required")
    @Column(nullable = false)
    private String officeAddress;

    @NotBlank(message = "Working hours are required")
    @Column(nullable = false)
    private String workingHours;

    @NotBlank(message = "Message cannot be empty")
    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Column(nullable = false)
    private LocalDateTime submittedAt;
    
    @Enumerated(EnumType.STRING)
    private ServiceStatus status;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    private String assignedEngineer;

    private LocalDateTime updatedAt;

    private boolean deleted = false;
}