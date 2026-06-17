package com.sgp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sgp.entity.Contact;
import com.sgp.enums.ServiceStatus;
import com.sgp.service.ContactService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    @Autowired
    private ContactService contactService;

    // 🔹 USER SUBMIT
    @PostMapping("/submit")
    public String submitContact(@Valid @RequestBody Contact contact) {
        return contactService.submitContact(contact);
    }

    // 🔹 ADMIN UPDATE STATUS
    @PutMapping("/admin/{id}/status")
    public String updateStatus(
            @PathVariable("id") Long id,
            @RequestParam("status") ServiceStatus status) {

        return contactService.updateStatus(id, status);
    }

    // 🔹 ADMIN FILTER BY STATUS
    @GetMapping("/admin/status/{status}")
    public List<Contact> getByStatus(@PathVariable ServiceStatus status) {
        return contactService.getByStatus(status);
    }
}