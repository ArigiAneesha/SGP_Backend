package com.sgp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sgp.dto.AdminDashboardResponse;
import com.sgp.entity.Contact;
import com.sgp.enums.ServiceStatus;
import com.sgp.service.AdminDashboardService;
import com.sgp.service.ContactService;

@RestController
@RequestMapping("/api/admin")
public class AdminDashboardController {

    @Autowired
    private AdminDashboardService dashboardService;

    @Autowired
    private ContactService contactService;

    // =========================
    // DASHBOARD STATS
    // =========================
    @GetMapping("/dashboard")
    public AdminDashboardResponse getDashboardStats() {
        return dashboardService.getDashboardStats();
    }

    // =========================
    // GET ALL CONTACTS
    // =========================
    @GetMapping("/contacts")
    public List<Contact> getAllContacts() {
        return contactService.getAllContacts();
    }

    // =========================
    // FILTER CONTACTS BY STATUS
    // =========================
    @GetMapping("/contacts/status/{status}")
    public List<Contact> getContactsByStatus(@PathVariable ServiceStatus status) {
        return contactService.getByStatus(status);
    }

    // =========================
    // CONTACT COUNT
    // =========================
    @GetMapping("/contacts/count")
    public long getContactsCount() {
        return contactService.getContactsCount();
    }
}