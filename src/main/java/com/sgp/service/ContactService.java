package com.sgp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sgp.entity.Contact;
import com.sgp.enums.Priority;
import com.sgp.enums.ServiceStatus;
import com.sgp.repository.ContactRepository;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private NotificationService notificationService;

    // 🔹 USER SUBMIT SERVICE REQUEST
    public String submitContact(Contact contact) {

        contact.setSubmittedAt(LocalDateTime.now());

        // Default workflow values
        contact.setStatus(ServiceStatus.PENDING);
        contact.setPriority(Priority.MEDIUM);
        contact.setUpdatedAt(LocalDateTime.now());

        contactRepository.save(contact);

        // Admin notification
        notificationService.notifyAdminServiceRequest(
                contact.getServiceType(),
                contact.getCompanyName(),
                contact.getOfficialEmail(),
                contact.getPhoneNumber(),
                contact.getOfficeAddress(),
                contact.getWorkingHours(),
                contact.getMessage()
        );

        return "Service request submitted successfully!";
    }

    // 🔹 ADMIN UPDATE STATUS
    @Transactional
    public String updateStatus(Long id, ServiceStatus status) {

        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service request not found"));

        contact.setStatus(status);
        contact.setUpdatedAt(LocalDateTime.now());

        contactRepository.save(contact);

        return "Service request status updated successfully!";
    }

    // 🔹 ADMIN FILTER BY STATUS
    public List<Contact> getByStatus(ServiceStatus status) {
        return contactRepository.findByStatus(status);
    }
    
 // =========================
 // GET ALL CONTACTS
 // =========================
 public List<Contact> getAllContacts() {
     return contactRepository.findAll();
 }

 // =========================
 // GET CONTACT COUNT
 // =========================
 public long getContactsCount() {
     return contactRepository.count();
 }
}