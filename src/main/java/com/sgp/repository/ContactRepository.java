package com.sgp.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sgp.entity.Contact;
import com.sgp.enums.ServiceStatus;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    List<Contact> findByStatus(ServiceStatus status);

    long countByStatus(ServiceStatus status);
}
